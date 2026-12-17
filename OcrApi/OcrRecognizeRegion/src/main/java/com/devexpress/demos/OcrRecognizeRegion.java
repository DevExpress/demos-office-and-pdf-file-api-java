package com.devexpress.demos;

import com.devexpress.docs.ocr.*;
import com.devexpress.docs.pdf.PdfDocument;
import com.devexpress.system.drawing.RectangleF;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.EnumMap;
import java.util.Map;

public class OcrRecognizeRegion {

    static final String INPUT_FILE_PATH = "SharedFiles/OCR/Report_Scan.pdf";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = OcrRecognizeRegion.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "RecognizedRegion";
    // Output format: "pdf" (searchable PDF), "txt" (plain text), or "json" (text with confidence values and bounds).
    static final String OUTPUT_FORMAT = "pdf";
    static final PageRegion REGION = PageRegion.HEADER;

    enum PageRegion {
        HEADER,
        BODY,
        FOOTER
    }

    // Header, body, and footer regions of an A4 page in points.
    static final Map<PageRegion, RectangleF> PREDEFINED_REGIONS = new EnumMap<>(Map.of(
        PageRegion.HEADER, new RectangleF(0, 762, 595, 79),
        PageRegion.BODY, new RectangleF(0, 140, 595, 610),
        PageRegion.FOOTER, new RectangleF(0, 0, 595, 128)));

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = OcrRecognizeRegion.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = recognizeRegion(inputResource, OUTPUT_FORMAT);
            }

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, OUTPUT_FILE_NAME + "." + OUTPUT_FORMAT);
            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                outputStream.writeTo(fos);
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static ByteArrayOutputStream recognizeRegion(InputStream documentStream, String outputFormat) {
        DocTrOcrProviderOptions providerOptions = new DocTrOcrProviderOptions();
        providerOptions.setDetectPageOrientation(false);
        try (DocTrOcrProvider provider = new DocTrOcrProvider(providerOptions);
             PdfDocument document = new PdfDocument(documentStream)) {
            OcrEngine engine = new OcrEngine(provider);

            PdfDocumentRecognitionOptions options = new PdfDocumentRecognitionOptions();
            options.setRegions(List.of(PREDEFINED_REGIONS.get(REGION)));

            PdfDocumentRecognitionResult result = engine.recognizePdfDocument(document, options);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            if (outputFormat.equals("pdf")) {
                try (PdfDocument pdf = result.toPdf()) {
                    pdf.save(outputStream);
                }
            } else {
                List<PdfPageRecognitionResult> pages = result.getPageResults();
                String content = outputFormat.equals("json") ? toJson(pages, "  \"region\": " + quote(regionName(REGION)) + ",\n") : toText(pages);
                outputStream.writeBytes(content.getBytes(StandardCharsets.UTF_8));
            }
            return outputStream;
        }
    }

    static String regionName(PageRegion region) {
        String name = region.name();
        return name.charAt(0) + name.substring(1).toLowerCase();
    }

    static String toText(List<PdfPageRecognitionResult> pages) {
        List<String> lines = new ArrayList<>();
        for (PdfPageRecognitionResult page : pages) {
            for (PdfTextFragment fragment : page.getTextFragments())
                lines.add(fragment.getText());
        }
        String text = String.join(System.lineSeparator(), lines);
        return !text.isEmpty() ? text : "Nothing found";
    }

    static String toJson(List<PdfPageRecognitionResult> pages, String header) {
        StringBuilder json = new StringBuilder("{\n").append(header).append("  \"pages\": [");
        for (int i = 0; i < pages.size(); i++) {
            PdfPageRecognitionResult page = pages.get(i);
            json.append(i == 0 ? "\n" : ",\n").append("    { \"page\": ").append(page.getPageIndex() + 1).append(", \"fragments\": ");
            appendFragments(json, page.getTextFragments(), "    ");
            json.append(" }");
        }
        return json.append(pages.isEmpty() ? "]\n}" : "\n  ]\n}").toString();
    }

    static void appendFragments(StringBuilder json, List<PdfTextFragment> fragments, String indent) {
        json.append("[");
        for (int i = 0; i < fragments.size(); i++) {
            PdfTextFragment fragment = fragments.get(i);
            json.append(i == 0 ? "\n" : ",\n").append(indent).append("  { ");
            appendElement(json, fragment.getText(), fragment.getConfidence(), fragment.getBounds());
            json.append(", \"words\": ");
            appendWords(json, fragment.getWords(), indent + "  ");
            json.append(" }");
        }
        json.append(fragments.isEmpty() ? "]" : "\n" + indent + "]");
    }

    static void appendWords(StringBuilder json, List<PdfTextWord> words, String indent) {
        json.append("[");
        for (int i = 0; i < words.size(); i++) {
            PdfTextWord word = words.get(i);
            json.append(i == 0 ? "\n" : ",\n").append(indent).append("  { ");
            appendElement(json, word.getText(), word.getConfidence(), word.getBounds());
            json.append(" }");
        }
        json.append(words.isEmpty() ? "]" : "\n" + indent + "]");
    }

    static void appendElement(StringBuilder json, String text, Float confidence, RectangleF bounds) {
        json.append("\"text\": ").append(quote(text))
            .append(", \"confidence\": ").append(confidence == null ? "null" : format(round(confidence, 3)))
            .append(", \"bounds\": { \"x\": ").append(format(round(bounds.getX(), 2)))
            .append(", \"y\": ").append(format(round(bounds.getY(), 2)))
            .append(", \"width\": ").append(format(round(bounds.getWidth(), 2)))
            .append(", \"height\": ").append(format(round(bounds.getHeight(), 2))).append(" }");
    }

    static float round(float value, int digits) {
        return BigDecimal.valueOf(value).setScale(digits, RoundingMode.HALF_EVEN).floatValue();
    }

    static String format(float value) {
        return new BigDecimal(Float.toString(value)).stripTrailingZeros().toPlainString();
    }

    static String quote(String text) {
        StringBuilder result = new StringBuilder("\"");
        for (char c : text.toCharArray()) {
            switch (c) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> {
                    if (c < 0x20)
                        result.append(String.format("\\u%04x", (int) c));
                    else
                        result.append(c);
                }
            }
        }
        return result.append('"').toString();
    }
}
