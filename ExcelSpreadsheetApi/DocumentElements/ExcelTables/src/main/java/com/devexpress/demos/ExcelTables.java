package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.*;

import java.io.*;
import java.util.List;

public class ExcelTables {

    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelTables.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Table_Document.xlsx";
    static final int NUMBER_OF_ROWS = 5;
    static final int NUMBER_OF_COLUMNS = 5;
    static final boolean USE_CUSTOM_TABLE_STYLE = false;
    static final boolean SHOW_TOTALS = true;
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream = generateDocumentWithTable(NUMBER_OF_ROWS, NUMBER_OF_COLUMNS, true,
                USE_CUSTOM_TABLE_STYLE, SHOW_TOTALS, OUTPUT_FORMAT);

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

    static ByteArrayOutputStream generateDocumentWithTable(int rowCount, int columnCount, boolean hasHeaders,
            boolean useCustomTableStyle, boolean showTotals, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);

            int startRow = hasHeaders ? 1 : 0;
            ICellRange range = worksheet.getRange(0, 0, startRow + rowCount, columnCount);
            ICellCollection cells = worksheet.getCells();

            if (hasHeaders) {
                for (int column = 0; column < columnCount; column++)
                    cells.get(0, column).setValue(CellValue.fromText("Header " + (column + 1)));
            }

            for (int row = 0; row < rowCount; row++) {
                for (int column = 0; column < columnCount; column++) {
                    String cellText = column == 0 ? "Row " + (row + 1) : "Data " + (row + 1) + "-" + (column + 1);
                    cells.get(startRow + row, column).setValue(CellValue.fromText(cellText));
                }
            }

            Table table = new Table(range.getTopRowIndex(), range.getLeftColumnIndex(), range.getRowCount(), range.getColumnCount());

            if (useCustomTableStyle) {
                table.setStyleName(createCustomTableStyle(workbook.getTableStyles(), "CustomTableStyle").getName());
            } else {
                table.setStyleName(PredefinedTableStyleNames.DARK_9);
            }

            if (showTotals) {
                table.setHasTotalRow(true);
                List<TableColumn> columns = table.getColumns();
                columns.get(columns.size() - 1).setTotalRowFunction(TotalRowFunction.COUNT);
            }

            worksheet.getTables().add(table, hasHeaders);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static TableStyle createCustomTableStyle(ITableStyleCollection tableStyles, String styleName) {
        TableStyle customTableStyle = tableStyles.add(styleName);

        DifferentialFormat wholeTableFormat = new DifferentialFormat();
        wholeTableFormat.setFont(new DifferentialFontFormat().withColor(new CellColor(107, 107, 107)));
        customTableStyle.getWholeTable().setFormat(wholeTableFormat);

        DifferentialFormat headerRowFormat = new DifferentialFormat();
        headerRowFormat.setFill(new DifferentialSolidFillFormat(new CellColor(64, 66, 166)));
        headerRowFormat.setFont(new DifferentialFontFormat().withColor(new CellColor(255, 255, 255)).withBold(true));
        customTableStyle.getHeaderRow().setFormat(headerRowFormat);

        DifferentialFormat totalRowFormat = new DifferentialFormat();
        totalRowFormat.setFill(new DifferentialSolidFillFormat(new CellColor(115, 193, 211)));
        totalRowFormat.setFont(new DifferentialFontFormat().withColor(new CellColor(255, 255, 255)).withBold(true));
        customTableStyle.getTotalRow().setFormat(totalRowFormat);

        TableStyleStripeElement secondRowStripeStyle = customTableStyle.getSecondRowStripe();
        DifferentialFormat secondRowStripeFormat = new DifferentialFormat();
        secondRowStripeFormat.setFill(new DifferentialSolidFillFormat(new CellColor(234, 234, 234)));
        secondRowStripeStyle.setFormat(secondRowStripeFormat);
        secondRowStripeStyle.setStripeSize(1);

        return customTableStyle;
    }
}
