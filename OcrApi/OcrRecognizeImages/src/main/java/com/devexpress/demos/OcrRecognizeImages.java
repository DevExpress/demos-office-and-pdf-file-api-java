package com.devexpress.demos;

import com.devexpress.docs.ocr.*;
import com.devexpress.docs.pdf.PdfDocument;
import com.devexpress.drawing.DXImage;
import com.devexpress.system.drawing.RectangleF;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class OcrRecognizeImages {

    static final String INPUT_FILE_PATH = "SharedFiles/OCR/Letter_Scan.jpg";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = OcrRecognizeImages.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "RecognizedImage";
    // Output format: "pdf" (searchable PDF), "txt" (plain text), or "json" (text with confidence values and bounds).
    static final String OUTPUT_FORMAT = "pdf";

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = OcrRecognizeImages.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = recognizeImage(inputResource, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream recognizeImage(InputStream imageStream, String outputFormat) {
        DocTrOcrProviderOptions providerOptions = new DocTrOcrProviderOptions();
        providerOptions.setDetectPageOrientation(true);
        try (DocTrOcrProvider provider = new DocTrOcrProvider(providerOptions);
             DXImage image = DXImage.fromStream(imageStream)) {
            OcrEngine engine = new OcrEngine(provider);

            ImageRecognitionResults results = engine.recognizeImages(List.of(image));

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            if (outputFormat.equals("pdf")) {
                PdfGenerationOptions pdfOptions = new PdfGenerationOptions();
                pdfOptions.setAdjustContentRotation(true);
                try (PdfDocument document = results.toPdf(pdfOptions)) {
                    document.save(outputStream);
                }
            } else {
                List<ImageTextFragment> fragments = results.getImageResults().get(0).getTextFragments();
                String content = outputFormat.equals("json") ? toJson(fragments) : toText(fragments);
                outputStream.writeBytes(content.getBytes(StandardCharsets.UTF_8));
            }
            return outputStream;
        }
    }

    static String toText(List<ImageTextFragment> fragments) {
        List<String> lines = new ArrayList<>();
        for (ImageTextFragment fragment : fragments)
            lines.add(fragment.getText());
        String text = String.join(System.lineSeparator(), lines);
        return !text.isEmpty() ? text : "Nothing found";
    }

    static String toJson(List<ImageTextFragment> fragments) {
        StringBuilder json = new StringBuilder("{\n  \"fragments\": ");
        appendFragments(json, fragments, "  ");
        return json.append("\n}").toString();
    }

    static void appendFragments(StringBuilder json, List<ImageTextFragment> fragments, String indent) {
        json.append("[");
        for (int i = 0; i < fragments.size(); i++) {
            ImageTextFragment fragment = fragments.get(i);
            json.append(i == 0 ? "\n" : ",\n").append(indent).append("  { ");
            appendElement(json, fragment.getText(), fragment.getConfidence(), fragment.getBounds());
            json.append(", \"words\": ");
            appendWords(json, fragment.getWords(), indent + "  ");
            json.append(" }");
        }
        json.append(fragments.isEmpty() ? "]" : "\n" + indent + "]");
    }

    static void appendWords(StringBuilder json, List<ImageTextWord> words, String indent) {
        json.append("[");
        for (int i = 0; i < words.size(); i++) {
            ImageTextWord word = words.get(i);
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
