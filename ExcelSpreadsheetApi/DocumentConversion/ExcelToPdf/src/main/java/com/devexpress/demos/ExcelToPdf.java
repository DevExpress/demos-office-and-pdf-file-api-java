package com.devexpress.demos;

import com.devexpress.docs.pdf.DocumentExportOptions;
import com.devexpress.docs.pdf.PdfACompatibility;
import com.devexpress.docs.pdf.PdfUACompatibility;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.exports.PdfExportOptions;

import java.io.*;

public class ExcelToPdf {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelToPdf.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "ConvertedDocument.pdf";
    static final PdfACompatibility PDF_A = PdfACompatibility.NONE;
    static final PdfUACompatibility PDF_UA = PdfUACompatibility.NONE;
    static final String TITLE = "Custom Title";
    static final String AUTHOR = "Custom Author";
    static final String SUBJECT = "";
    static final String KEYWORDS = "";

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelToPdf.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = convertToPdf(inputResource, PDF_A, PDF_UA, AUTHOR, TITLE, SUBJECT, KEYWORDS);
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

    static ByteArrayOutputStream convertToPdf(InputStream inputStream, PdfACompatibility pdfAConformance,
            PdfUACompatibility pdfUACompatibility, String author, String title, String subject, String keywords) {
        try (Workbook workbook = new Workbook(inputStream)) {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            PdfExportOptions exportOptions = new PdfExportOptions();
            exportOptions.setPdfACompatibility(pdfAConformance);
            exportOptions.setPdfUACompatibility(pdfUACompatibility);
            DocumentExportOptions documentOptions = exportOptions.getDocumentOptions();

            documentOptions.setAuthor(author);
            documentOptions.setTitle(title);
            documentOptions.setSubject(subject);
            documentOptions.setKeywords(keywords);

            workbook.exportToPdf(outputStream, exportOptions);
            return outputStream;
        }
    }
}
