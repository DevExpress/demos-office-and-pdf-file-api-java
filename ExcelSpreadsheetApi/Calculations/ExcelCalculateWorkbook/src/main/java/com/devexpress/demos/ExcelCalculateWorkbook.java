package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.CalculationMode;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;

import java.io.*;

public class ExcelCalculateWorkbook {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelCalculateWorkbook.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Calculated_Document.pdf";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;
    static final CalculationMode DOCUMENT_CALCULATION_MODE = null;
    static final boolean EXPORT_TO_PDF = true;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelCalculateWorkbook.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = calculateWorkbook(inputResource, DOCUMENT_CALCULATION_MODE, EXPORT_TO_PDF, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream calculateWorkbook(InputStream inputStream, CalculationMode documentCalculationMode,
            boolean exportToPdf, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            workbook.calculate();

            if (documentCalculationMode != null)
                workbook.getCalculationOptions().setMode(documentCalculationMode);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            if (exportToPdf)
                workbook.exportToPdf(outputStream);
            else
                workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
