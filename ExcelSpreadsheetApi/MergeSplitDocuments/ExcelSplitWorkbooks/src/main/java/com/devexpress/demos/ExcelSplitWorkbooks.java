package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.ISheetCollection;
import com.devexpress.docs.spreadsheet.Sheet;
import com.devexpress.docs.spreadsheet.SheetType;
import com.devexpress.docs.spreadsheet.SheetVisibility;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.WorkbookExtractionOptions;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExcelSplitWorkbooks {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/TrendlineAnalysis_Template.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelSplitWorkbooks.class.getSimpleName();
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;
    static final boolean SPLIT_VISIBLE_ONLY = true;

    public static void main(String[] args) {
        try {
            List<ByteArrayOutputStream> documentStreams;
            try (InputStream inputResource = ExcelSplitWorkbooks.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                documentStreams = splitWorkbook(SPLIT_VISIBLE_ONLY, inputResource, OUTPUT_FORMAT);
            }

            if (documentStreams.isEmpty())
                throw new IllegalStateException("Failed to split workbook.");

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            deleteDirectory(outputDirectory);
            outputDirectory.mkdirs();

            for (int index = 0; index < documentStreams.size(); index++) {
                File outputFile = new File(outputDirectory, "worksheet_" + (index + 1) + ".xlsx");
                try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                    documentStreams.get(index).writeTo(fos);
                }
            }
            System.out.println("Created " + outputDirectory.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static List<ByteArrayOutputStream> splitWorkbook(boolean splitVisibleOnly, InputStream inputStream, DocumentFormat outputFormat) {
        try (Workbook sourceWorkbook = new Workbook(inputStream)) {
            WorkbookExtractionOptions options = new WorkbookExtractionOptions();
            options.setUnhideSheets(true);

            ISheetCollection sheets = sourceWorkbook.getSheets();
            List<ByteArrayOutputStream> documentStreams = new ArrayList<>();
            for (int index = 0; index < sheets.getCount(); index++) {
                if (!shouldExtractSheet(splitVisibleOnly, sheets.get(index)))
                    continue;

                try (Workbook targetWorkbook = sourceWorkbook.extract(options, index)) {
                    targetWorkbook.calculate();

                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    targetWorkbook.save(outputStream, outputFormat);
                    documentStreams.add(outputStream);
                }
            }
            return Collections.unmodifiableList(documentStreams);
        }
    }

    static boolean shouldExtractSheet(boolean splitVisibleOnly, Sheet sheet) {
        if (sheet.getType() == SheetType.CHART_SHEET)
            return false;
        if (splitVisibleOnly)
            return sheet.getVisibility().equals(SheetVisibility.VISIBLE);
        return !sheet.getVisibility().equals(SheetVisibility.VERY_HIDDEN);
    }

    static void deleteDirectory(File directory) {
        File[] children = directory.listFiles();
        if (children != null) {
            for (File child : children)
                deleteDirectory(child);
        }
        directory.delete();
    }
}
