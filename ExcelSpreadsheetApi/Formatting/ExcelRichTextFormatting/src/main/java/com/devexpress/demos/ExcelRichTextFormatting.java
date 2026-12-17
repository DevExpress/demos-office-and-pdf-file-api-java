package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.CellColor;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.FontFormat;
import com.devexpress.docs.spreadsheet.RichText;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;

public class ExcelRichTextFormatting {

    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelRichTextFormatting.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Rich_Text_Formatting.xlsx";
    static final String FIRST_TEXT_PART = "Rich";
    static final String SECOND_TEXT_PART = "Text";
    static final String THIRD_TEXT_PART = "Formatting";
    static final CellColor FIRST_PART_COLOR = fromHtml("#C59FC9");
    static final CellColor SECOND_PART_COLOR = fromHtml("#2C608E");
    static final CellColor THIRD_PART_COLOR = fromHtml("#2F244F");
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream = createWorkbookWithRichTextFormatting(FIRST_TEXT_PART, SECOND_TEXT_PART,
                THIRD_TEXT_PART, FIRST_PART_COLOR, SECOND_PART_COLOR, THIRD_PART_COLOR, OUTPUT_FORMAT);

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, OUTPUT_FILE_NAME);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                outputStream.writeTo(fos);
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static ByteArrayOutputStream createWorkbookWithRichTextFormatting(String firstTextPart, String secondTextPart,
            String thirdTextPart, CellColor firstPartColor, CellColor secondPartColor, CellColor thirdPartColor,
            DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Rich Text Formatting");

            RichText richText = new RichText()
                .addRun(firstTextPart + " ", new FontFormat("Arial", 14).withColor(firstPartColor))
                .addRun(secondTextPart + " ", new FontFormat("Tahoma", 14).withColor(secondPartColor))
                .addRun(thirdTextPart, new FontFormat("Castellar", 14).withColor(thirdPartColor));
            worksheet.getCells().get("A1").setRichText(richText);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static CellColor fromHtml(String htmlColor) {
        int rgb = Integer.parseInt(htmlColor.substring(1), 16);
        return CellColor.fromRgb((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
    }
}
