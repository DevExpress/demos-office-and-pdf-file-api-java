#!/usr/bin/env python3
"""
Run the console demos installed with --init-script .github/scripts/demo-run-info.gradle.
Each demo must exit successfully and create a non-empty file in Output/<DemoName>.
Usage:
    run-java-demos.py <demos-dir> [--timeout SECONDS] [--report PATH]
"""
from __future__ import annotations

import argparse
import json
import os
import shutil
import subprocess
import sys
import tempfile
import time
from pathlib import Path
from xml.sax.saxutils import escape, quoteattr


def java_command() -> str:
    """Absolute path to the java launcher (honours JAVA_HOME), else 'java' from PATH."""
    java_home = os.environ.get("JAVA_HOME")
    if java_home:
        exe = "java.exe" if os.name == "nt" else "java"
        candidate = Path(java_home) / "bin" / exe
        if candidate.is_file():
            return str(candidate)
    return "java"


def discover(demos_dir: Path):
    """Return (project folder, demo-run.json files) pairs for all source projects, including projects without install or launch metadata."""
    projects = {src.parents[2]: [] for src in demos_dir.glob("**/src/main/java")}
    for info in demos_dir.glob("**/build/install/*/demo-run.json"):
        projects.setdefault(info.parents[3], []).append(info)
    return sorted(projects.items())


def run_one(java: str, project: Path, configs: list[Path], timeout: int):
    """Run a single demo; return (exit_code, combined_output, duration_s, timed_out)."""
    start = time.monotonic()
    if len(configs) != 1:
        return 1, f"Expected one demo-run.json under {project / 'build/install'}, found {len(configs)}", 0, False
    config = configs[0]
    workdir = tempfile.mkdtemp()
    try:
        info = json.loads(config.read_text(encoding="utf-8"))
        # A wildcard keeps the command short on Windows even with many dependencies.
        cmd = [java, *info["jvmArgs"], "-cp", str(config.parent / "lib" / "*"), info["mainClass"]]
        proc = subprocess.run(
            cmd,
            cwd=workdir,
            stdout=subprocess.PIPE,
            stderr=subprocess.STDOUT,
            timeout=timeout,
        )
        code = proc.returncode
        output = proc.stdout.decode("utf-8", "replace")
        timed_out = False
        if code == 0:
            result_dir = Path(workdir) / "Output" / project.name
            if not any(f.is_file() and f.stat().st_size for f in result_dir.rglob("*")):
                code = 1
                output += f"\n{info['mainClass']} produced no non-empty files in Output/{project.name}"
    except (OSError, ValueError, KeyError, TypeError) as exc:
        code, output, timed_out = 1, f"Cannot run demo using {config}: {exc}", False
    except subprocess.TimeoutExpired as exc:
        code = 124
        captured = exc.stdout.decode("utf-8", "replace") if exc.stdout else ""
        output = f"{captured}\n[killed after {timeout}s timeout]"
        timed_out = True
    finally:
        shutil.rmtree(workdir, ignore_errors=True)
    return code, output, time.monotonic() - start, timed_out


def write_report(path: Path, results, suite_time: float) -> None:
    total = len(results)
    failures = sum(1 for r in results if r["code"] != 0)
    lines = ['<?xml version="1.0" encoding="UTF-8"?>']
    lines.append(
        f'<testsuite name="Java Demos" tests="{total}" failures="{failures}" '
        f'errors="0" skipped="0" time="{suite_time:.0f}">'
    )
    for r in results:
        attrs = (
            f"name={quoteattr(r['name'])} "
            f"classname={quoteattr(r['classname'])} "
            f'time="{r["time"]:.0f}"'
        )
        if r["code"] == 0:
            lines.append(f"  <testcase {attrs}/>")
        else:
            lines.append(f"  <testcase {attrs}>")
            lines.append(f'    <failure message="Demo check failed (code {r["code"]})">')
            lines.append(escape(r["output"]))
            lines.append("    </failure>")
            lines.append("  </testcase>")
    lines.append("</testsuite>")
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text("\n".join(lines) + "\n", encoding="utf-8")


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("demos_dir", type=Path, help="Console demos root (contains settings.gradle).")
    parser.add_argument("--timeout", type=int, default=180, help="Hard timeout per demo, seconds.")
    parser.add_argument("--report", type=Path, default=None, help="JUnit XML output path.")
    args = parser.parse_args()

    demos_dir = args.demos_dir.resolve()
    report = args.report or (demos_dir / "build" / "demo-test-results" / "TEST-java-demos.xml")

    demos = discover(demos_dir)
    if not demos:
        print(
            "::error title=No demos found::No Java demos or demo-run.json files found",
            file=sys.stderr,
        )
        return 1

    java = java_command()
    print(f"Discovered {len(demos)} demo application(s) under {demos_dir}; java: {java}")
    results = []
    suite_start = time.monotonic()
    for project, configs in demos:
        name = project.name
        classname = ".".join(project.relative_to(demos_dir).parent.parts) or name
        code, output, duration, timed_out = run_one(java, project, configs, args.timeout)
        if code == 0:
            print(f"PASS ({duration:.0f}s): {classname}.{name}")
        else:
            note = " (timeout)" if timed_out else ""
            print(f"::error title=Demo failed::{classname}.{name} failed with code {code}{note}")
            print(f"----- output of {classname}.{name} -----")
            print(output)
            print("----------------------------------------------------------")
        results.append(
            {"classname": classname, "name": name, "code": code, "output": output, "time": duration}
        )
    suite_time = time.monotonic() - suite_start

    write_report(report, results, suite_time)

    failures = sum(1 for r in results if r["code"] != 0)
    print(f"Ran {len(results)} demo application(s); {failures} failed. Report: {report}")
    if failures:
        print(
            f"::error title=Java Demos Failed::{failures} of {len(results)} "
            "demo application(s) failed validation"
        )
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())
