package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.CellValue;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.ICellRange;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;
import java.util.Locale;

public class ExcelSortData {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/SortSample.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelSortData.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Sorted_Data.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelSortData.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = sortBySingleColumn(inputResource, "Continent", true, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream sortBySingleColumn(InputStream inputStream, String columnName, boolean ascending, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            ICellRange range = worksheet.get("A3:F22");
            int columnIndex = getColumnIndexByName(columnName);

            worksheet.sort(range, columnIndex, ascending);

            String order = ascending ? "ascending" : "descending";
            worksheet.getCells().get("D1").setValue(CellValue.fromText("Sort by column with index = " + columnIndex + " in " + order + " order"));

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static int getColumnIndexByName(String columnName) {
        return switch (columnName.toLowerCase(Locale.ROOT)) {
            case "continent" -> 0;
            case "country" -> 1;
            case "symbol" -> 2;
            case "population" -> 3;
            case "gdp" -> 4;
            case "area" -> 5;
            default -> 0;
        };
    }
}
