package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.AutoFilter;
import com.devexpress.docs.spreadsheet.AutoFilterColumn;
import com.devexpress.docs.spreadsheet.CellValue;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.FilterValue;
import com.devexpress.docs.spreadsheet.ValueFilterCriteria;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;
import java.util.List;
import java.util.Locale;

public class ExcelFilterData {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/FilterSample.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelFilterData.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Filtered_Data.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelFilterData.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = filterByMultipleValues(inputResource, List.of("Mozzarella di Giovanni", "Gorgonzola Telino"), OUTPUT_FORMAT);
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

    static ByteArrayOutputStream filterByMultipleValues(InputStream inputStream, List<String> selectedProductFilterValues, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            Worksheet regionalSalesWorksheet = getRegionalSalesWorksheet(workbook);

            List<String> values = selectedProductFilterValues == null || selectedProductFilterValues.isEmpty()
                ? List.of("Mozzarella di Giovanni", "Gorgonzola Telino")
                : selectedProductFilterValues;
            FilterValue[] filterValues = values.stream()
                .map(value -> new FilterValue(CellValue.fromText(value)))
                .toArray(FilterValue[]::new);

            AutoFilter autoFilter = enableFilter(regionalSalesWorksheet);

            AutoFilterColumn productsAutoFilterColumn = autoFilter.getColumns().get(getColumnIndexByName("Product"));
            productsAutoFilterColumn.setCriteria(new ValueFilterCriteria(filterValues));

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static Worksheet getRegionalSalesWorksheet(Workbook workbook) {
        for (Worksheet sheet : workbook.getWorksheets()) {
            if ("Regional Sales".equals(sheet.getName()))
                return sheet;
        }
        throw new IllegalStateException("Worksheet not found: Regional Sales");
    }

    static int getColumnIndexByName(String columnName) {
        return switch (columnName.toLowerCase(Locale.ROOT)) {
            case "region" -> 0;
            case "product" -> 1;
            case "sales" -> 2;
            case "reported date" -> 3;
            default -> 0;
        };
    }

    static AutoFilter enableFilter(Worksheet worksheet) {
        worksheet.setAutoFilter(new AutoFilter(worksheet.get("B2:E23")));
        return worksheet.getAutoFilter();
    }
}
