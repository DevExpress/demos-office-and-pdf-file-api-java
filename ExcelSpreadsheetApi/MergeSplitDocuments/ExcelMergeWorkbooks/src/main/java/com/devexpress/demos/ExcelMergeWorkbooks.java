package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExcelMergeWorkbooks {

    static final String[] INPUT_FILE_PATHS = {
        "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx",
        "SharedFiles/Spreadsheet/DocumentForProtection.xlsx"
    };
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelMergeWorkbooks.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Merged_Document.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            List<InputStream> inputStreams = new ArrayList<>();
            ByteArrayOutputStream outputStream;
            try {
                for (String inputFilePath : INPUT_FILE_PATHS) {
                    InputStream inputResource = ExcelMergeWorkbooks.class.getResourceAsStream("/" + inputFilePath);
                    if (inputResource == null)
                        throw new FileNotFoundException("Resource not found: " + inputFilePath);
                    inputStreams.add(inputResource);
                }
                outputStream = mergeWorkbooks(inputStreams, OUTPUT_FORMAT);
            } finally {
                for (InputStream inputStream : inputStreams)
                    inputStream.close();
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

    static ByteArrayOutputStream mergeWorkbooks(List<InputStream> inputStreams, DocumentFormat outputFormat) {
        try (Workbook finalWorkbook = new Workbook(inputStreams.get(0))) {
            for (int i = 1; i < inputStreams.size(); i++) {
                try (Workbook currentWorkbook = new Workbook(inputStreams.get(i))) {
                    finalWorkbook.append(currentWorkbook);
                }
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            finalWorkbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
