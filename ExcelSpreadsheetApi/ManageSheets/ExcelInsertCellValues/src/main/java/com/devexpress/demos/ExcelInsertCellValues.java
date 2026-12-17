package com.devexpress.demos;

import com.devexpress.docs.OfficeImage;
import com.devexpress.docs.spreadsheet.CellValue;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.FontFormat;
import com.devexpress.docs.spreadsheet.ICellCollection;
import com.devexpress.docs.spreadsheet.NumberFormat;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;
import com.devexpress.drawing.DXImage;

import java.io.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

public class ExcelInsertCellValues {

    static final String IMAGE_FILE_PATH = "SharedFiles/DevExpress.png";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelInsertCellValues.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Cell_Values.xlsx";
    static final String TEXT_VALUE = "Sample Text";
    static final double NUMERIC_VALUE = 0.0;
    static final Instant DATE_VALUE = LocalDate.now().atStartOfDay(ZoneOffset.UTC).toInstant();
    static final String NUMBER_FORMAT = "0.00";
    static final String DATE_FORMAT = "mm-dd-yy";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream imageResource = ExcelInsertCellValues.class.getResourceAsStream("/" + IMAGE_FILE_PATH)) {
                if (imageResource == null)
                    throw new FileNotFoundException("Resource not found: " + IMAGE_FILE_PATH);
                outputStream = insertCellValues(TEXT_VALUE, NUMERIC_VALUE, DATE_VALUE, imageResource, NUMBER_FORMAT, DATE_FORMAT, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream insertCellValues(String textCellValue, double numericCellValue, Instant dateCellValue,
            InputStream imageStream, String numberFormat, String dateFormat, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet firstWorksheet = workbook.getWorksheets().get(0);
            firstWorksheet.setName("Inserted Cell Values");
            ICellCollection cells = firstWorksheet.getCells();

            cells.get("A1").setValue(CellValue.fromText("Text Value"));
            cells.get("B1").setValue(CellValue.fromText("Numeric Value"));
            cells.get("C1").setValue(CellValue.fromText("Date Value"));
            cells.get("D1").setValue(CellValue.fromText("Image"));
            firstWorksheet.get("A1:D1").applyFont(new FontFormat(FontFormat.DEFAULT_NAME, FontFormat.DEFAULT_SIZE).withBold(true));

            cells.get("A2").setValue(CellValue.fromText(textCellValue));
            cells.get("B2").setValue(CellValue.fromNumeric(numericCellValue));
            cells.get("B2").getFormat().setNumberFormat(new NumberFormat(numberFormat));
            cells.get("C2").setDateValue(dateCellValue, new NumberFormat(dateFormat));
            firstWorksheet.get("A1:C2").autoFitColumns();

            cells.get("D2").setImage(new OfficeImage(DXImage.fromStream(imageStream)));
            firstWorksheet.getColumns().get("D").setWidth(18.0);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
