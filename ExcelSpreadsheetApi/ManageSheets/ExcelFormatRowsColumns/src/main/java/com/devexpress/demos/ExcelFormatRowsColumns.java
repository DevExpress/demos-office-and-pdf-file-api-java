package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;
import java.util.function.Consumer;

public class ExcelFormatRowsColumns {

    enum FormatOperationType {
        ADD,
        REMOVE,
        SET_SIZE,
        HIDE,
        AUTO_FIT
    }

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelFormatRowsColumns.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Modified_Document.xlsx";
    static final boolean FORMAT_ROWS = true;
    static final FormatOperationType OPERATION_TYPE = FormatOperationType.ADD;
    static final int ROW_COUNT = 1;
    static final int COLUMN_COUNT = 1;
    static final int START_ROW_INDEX = 1;
    static final int START_COLUMN_INDEX = 1;
    static final double ROW_HEIGHT = 150;
    static final double COLUMN_WIDTH = 20;
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelFormatRowsColumns.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = process(inputResource);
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

    static ByteArrayOutputStream process(InputStream inputStream) {
        if (FORMAT_ROWS) {
            int startRowIndex = START_ROW_INDEX - 1;
            return switch (OPERATION_TYPE) {
                case REMOVE -> removeRows(inputStream, ROW_COUNT, startRowIndex, OUTPUT_FORMAT);
                case SET_SIZE -> setSizeRows(inputStream, ROW_COUNT, startRowIndex, ROW_HEIGHT, OUTPUT_FORMAT);
                case HIDE -> hideRows(inputStream, ROW_COUNT, startRowIndex, OUTPUT_FORMAT);
                case AUTO_FIT -> autoFitRows(inputStream, ROW_COUNT, startRowIndex, OUTPUT_FORMAT);
                default -> addRows(inputStream, ROW_COUNT, startRowIndex, OUTPUT_FORMAT);
            };
        }
        int startColumnIndex = START_COLUMN_INDEX - 1;
        return switch (OPERATION_TYPE) {
            case REMOVE -> removeColumns(inputStream, COLUMN_COUNT, startColumnIndex, OUTPUT_FORMAT);
            case SET_SIZE -> setSizeColumns(inputStream, COLUMN_COUNT, startColumnIndex, COLUMN_WIDTH, OUTPUT_FORMAT);
            case HIDE -> hideColumns(inputStream, COLUMN_COUNT, startColumnIndex, OUTPUT_FORMAT);
            case AUTO_FIT -> autoFitColumns(inputStream, COLUMN_COUNT, startColumnIndex, OUTPUT_FORMAT);
            default -> addColumns(inputStream, COLUMN_COUNT, startColumnIndex, OUTPUT_FORMAT);
        };
    }

    static ByteArrayOutputStream addRows(InputStream inputStream, int rowCount, int startRowIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> firstWorksheet.insertRows(startRowIndex, rowCount));
    }
    static ByteArrayOutputStream removeRows(InputStream inputStream, int rowCount, int startRowIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> firstWorksheet.deleteRows(startRowIndex, rowCount));
    }
    static ByteArrayOutputStream setSizeRows(InputStream inputStream, int rowCount, int startRowIndex, double rowHeight, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startRowIndex; i < startRowIndex + rowCount; i++) {
                firstWorksheet.getRows().get(i).setHeight(rowHeight);
            }
        });
    }
    static ByteArrayOutputStream hideRows(InputStream inputStream, int rowCount, int startRowIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startRowIndex; i < startRowIndex + rowCount; i++) {
                firstWorksheet.getRows().get(i).setVisible(false);
            }
        });
    }
    static ByteArrayOutputStream autoFitRows(InputStream inputStream, int rowCount, int startRowIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startRowIndex; i < startRowIndex + rowCount; i++) {
                firstWorksheet.getRows().get(i).autoFit();
            }
        });
    }
    static ByteArrayOutputStream addColumns(InputStream inputStream, int columnCount, int startColumnIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> firstWorksheet.insertColumns(startColumnIndex, columnCount));
    }
    static ByteArrayOutputStream removeColumns(InputStream inputStream, int columnCount, int startColumnIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> firstWorksheet.deleteColumns(startColumnIndex, columnCount));
    }
    static ByteArrayOutputStream setSizeColumns(InputStream inputStream, int columnCount, int startColumnIndex, double columnWidth, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startColumnIndex; i < startColumnIndex + columnCount; i++) {
                firstWorksheet.getColumns().get(i).setWidth(columnWidth);
            }
        });
    }
    static ByteArrayOutputStream hideColumns(InputStream inputStream, int columnCount, int startColumnIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startColumnIndex; i < startColumnIndex + columnCount; i++) {
                firstWorksheet.getColumns().get(i).setVisible(false);
            }
        });
    }
    static ByteArrayOutputStream autoFitColumns(InputStream inputStream, int columnCount, int startColumnIndex, DocumentFormat outputFormat) {
        return modifyFirstWorksheet(inputStream, outputFormat, firstWorksheet -> {
            for (int i = startColumnIndex; i < startColumnIndex + columnCount; i++) {
                firstWorksheet.getColumns().get(i).autoFit();
            }
        });
    }

    static ByteArrayOutputStream modifyFirstWorksheet(InputStream inputStream, DocumentFormat outputFormat, Consumer<Worksheet> modification) {
        try (Workbook workbook = new Workbook(inputStream)) {
            modification.accept(workbook.getWorksheets().get(0));
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
