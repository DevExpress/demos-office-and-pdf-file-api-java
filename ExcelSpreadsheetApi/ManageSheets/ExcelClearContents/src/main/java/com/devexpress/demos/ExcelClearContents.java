package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.ClearContentType;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.ICellRange;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;

public class ExcelClearContents {

    enum ClearMode {
        ALL,
        CELL_CONTENT,
        CELL_FORMATTING,
        CELL_HYPERLINKS,
        CELL_COMMENTS
    }

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelClearContents.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Modified_Document.xlsx";
    static final ClearMode CONTENT_CLEAR_MODE = ClearMode.ALL;
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelClearContents.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = clearContents(inputResource, CONTENT_CLEAR_MODE, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream clearContents(InputStream inputStream, ClearMode clearMode, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            Worksheet firstWorksheet = workbook.getWorksheets().get(0);

            ICellRange rangeToClear = firstWorksheet.getUsedRange();

            ClearContentType contentToClear = switch (clearMode) {
                case CELL_CONTENT -> ClearContentType.VALUES;
                case CELL_FORMATTING -> ClearContentType.FORMATS;
                case CELL_HYPERLINKS -> ClearContentType.HYPERLINKS;
                case CELL_COMMENTS -> ClearContentType.COMMENTS;
                default -> ClearContentType.ALL;
            };

            rangeToClear.clear(contentToClear);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
