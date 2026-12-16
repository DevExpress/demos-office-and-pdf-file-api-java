package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;

public class ExcelWorksheetOperations {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelWorksheetOperations.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Modified_Document.xlsx";
    static final String WORKSHEET_NAME = "New Worksheet";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelWorksheetOperations.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = addWorksheet(inputResource, WORKSHEET_NAME, OUTPUT_FORMAT);
            }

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

    static ByteArrayOutputStream addWorksheet(InputStream inputStream, String worksheetName, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            if (workbook.getWorksheets().contains(worksheetName)) {
                worksheetName += "_New";
            }

            workbook.getWorksheets().add(new Worksheet(worksheetName));

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
