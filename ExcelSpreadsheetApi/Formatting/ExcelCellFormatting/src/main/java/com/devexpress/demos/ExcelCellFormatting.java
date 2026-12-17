package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.AlignmentFormat;
import com.devexpress.docs.spreadsheet.CellColor;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.FillFormat;
import com.devexpress.docs.spreadsheet.FontFormat;
import com.devexpress.docs.spreadsheet.ICellRange;
import com.devexpress.docs.spreadsheet.SolidFillFormat;
import com.devexpress.docs.spreadsheet.SpreadsheetHorizontalAlignment;
import com.devexpress.docs.spreadsheet.SpreadsheetVerticalAlignment;
import com.devexpress.docs.spreadsheet.Style;
import com.devexpress.docs.spreadsheet.UnderlineType;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;

public class ExcelCellFormatting {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/DocumentForProtection.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelCellFormatting.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Cell_Formatting.xlsx";
    static final boolean CREATE_CUSTOM_STYLE = false;
    static final String FONT_NAME = "Segoe UI";
    static final double FONT_SIZE = 16d;
    static final CellFontStyle FONT_STYLE = CellFontStyle.REGULAR;
    static final CellColor FONT_COLOR = fromHtml("#000000");
    static final CellColor BACKGROUND_COLOR = fromHtml("#66CDFF");
    static final SpreadsheetHorizontalAlignment HORIZONTAL_ALIGNMENT = SpreadsheetHorizontalAlignment.GENERAL;
    static final SpreadsheetVerticalAlignment VERTICAL_ALIGNMENT = SpreadsheetVerticalAlignment.CENTER;
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelCellFormatting.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = formatWorkbook(inputResource, CREATE_CUSTOM_STYLE, FONT_NAME, FONT_COLOR, FONT_SIZE,
                    FONT_STYLE == CellFontStyle.BOLD || FONT_STYLE == CellFontStyle.BOLD_ITALIC,
                    FONT_STYLE == CellFontStyle.ITALIC || FONT_STYLE == CellFontStyle.BOLD_ITALIC,
                    BACKGROUND_COLOR, HORIZONTAL_ALIGNMENT, VERTICAL_ALIGNMENT, OUTPUT_FORMAT);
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

    static ByteArrayOutputStream formatWorkbook(InputStream inputStream, boolean createNewStyle, String fontName,
            CellColor fontColor, double fontSize, boolean bold, boolean italic, CellColor backgroundColor,
            SpreadsheetHorizontalAlignment horizontalAlignment, SpreadsheetVerticalAlignment verticalAlignment,
            DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook(inputStream)) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            ICellRange dataRange = worksheet.getDataRange();
            if (dataRange.getHasData()) {
                FontFormat font = new FontFormat(fontName, fontSize, fontColor, bold, italic, false, UnderlineType.NONE);
                SolidFillFormat fill = new SolidFillFormat(backgroundColor);
                AlignmentFormat alignment = new AlignmentFormat(horizontalAlignment, verticalAlignment);
                if (createNewStyle) {
                    Style customStyle = createStyle(workbook, font, fill, alignment);
                    applyCustomStyle(dataRange, customStyle);
                } else {
                    applyDirectFormatting(dataRange, font, fill, alignment);
                }
                dataRange.autoFitColumns();
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static Style createStyle(Workbook workbook, FontFormat font, FillFormat fill, AlignmentFormat alignment) {
        Style customStyle = new Style("Custom Style");
        customStyle.setFont(font);
        customStyle.setFill(fill);
        customStyle.setAlignment(alignment);
        workbook.getStyles().add(customStyle);
        return customStyle;
    }

    static void applyCustomStyle(ICellRange cellRange, Style style) {
        cellRange.applyFont(null);
        cellRange.applyFill(null);
        cellRange.applyAlignment(null);
        cellRange.setStyleName(style.getName());
    }

    static void applyDirectFormatting(ICellRange cellRange, FontFormat font, FillFormat fill, AlignmentFormat alignment) {
        cellRange.applyFont(font);
        cellRange.applyFill(fill);
        cellRange.applyAlignment(alignment);
    }

    static CellColor fromHtml(String htmlColor) {
        int rgb = Integer.parseInt(htmlColor.substring(1), 16);
        return CellColor.fromRgb((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
    }

    enum CellFontStyle {
        REGULAR,
        ITALIC,
        BOLD,
        BOLD_ITALIC
    }
}
