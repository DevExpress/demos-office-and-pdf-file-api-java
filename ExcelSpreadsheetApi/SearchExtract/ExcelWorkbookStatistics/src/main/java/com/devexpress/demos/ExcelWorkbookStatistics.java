package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.ChartBase;
import com.devexpress.docs.spreadsheet.IShapeCollection;
import com.devexpress.docs.spreadsheet.IWorksheetCollection;
import com.devexpress.docs.spreadsheet.PictureShape;
import com.devexpress.docs.spreadsheet.ShapeBase;
import com.devexpress.docs.spreadsheet.SheetVisibility;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.Worksheet;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class ExcelWorkbookStatistics {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelWorkbookStatistics.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Workbook_Statistics.txt";
    static final boolean SKIP_HIDDEN_WORKSHEETS = false;

    public static void main(String[] args) {
        try {
            String statisticsText;
            try (InputStream inputResource = ExcelWorkbookStatistics.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                statisticsText = generateWorkbookStatisticsText(inputResource, SKIP_HIDDEN_WORKSHEETS);
            }

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, OUTPUT_FILE_NAME);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                fos.write(statisticsText.getBytes(StandardCharsets.UTF_8));
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static String generateWorkbookStatisticsText(InputStream inputStream, boolean skipHiddenWorksheets) {
        StringBuilder output = new StringBuilder();
        String nl = System.lineSeparator();
        try (Workbook workbook = new Workbook(inputStream)) {
            IWorksheetCollection worksheets = workbook.getWorksheets();
            int worksheetCount = worksheets.getCount();
            int chartsheetCount = workbook.getChartSheets().getCount();
            int visibleWorksheetCount = 0;
            for (Worksheet worksheet : worksheets) {
                if (worksheet.getVisibility() == SheetVisibility.VISIBLE)
                    visibleWorksheetCount++;
            }

            output.append("BASIC WORKBOOK STATISTICS:").append(nl);
            output.append("-".repeat(35)).append(nl);
            output.append("Visible Worksheets: ").append(visibleWorksheetCount).append(nl);
            output.append("Total Worksheets: ").append(worksheetCount).append(nl);
            output.append("Total Chart Sheets: ").append(chartsheetCount).append(nl);
            output.append(nl);

            int totalUsedCells = 0;
            int totalTables = 0;
            int totalCharts = 0;
            int totalImages = 0;
            int totalShapes = 0;

            output.append("WORKSHEET STATISTICS:").append(nl);
            output.append("-".repeat(35)).append(nl);

            for (int index = 0; index < worksheetCount; index++) {
                Worksheet worksheet = worksheets.get(index);
                boolean isVisible = worksheet.getVisibility() == SheetVisibility.VISIBLE;
                if (skipHiddenWorksheets && !isVisible)
                    continue;

                output.append("-".repeat(25)).append(nl);
                output.append("Worksheet Index: ").append(index).append(nl);
                output.append("-".repeat(25)).append(nl);
                output.append("Name: ").append(worksheet.getName()).append(nl);
                output.append("Visible: ").append(isVisible ? "Yes" : "No").append(nl);
                output.append(nl);

                output.append("CELL DATA:").append(nl);
                int usedCellCount = worksheet.getCells().getCount();
                output.append("Used Cell Count: ").append(usedCellCount).append(nl);
                output.append("Used Range: ").append(worksheet.getUsedRange()).append(nl);
                output.append("Data Range: ").append(worksheet.getDataRange()).append(nl);
                totalUsedCells += usedCellCount;
                output.append(nl);

                output.append("ELEMENTS:").append(nl);
                int tablesCount = worksheet.getTables().size();
                output.append("Worksheet Tables Count: ").append(tablesCount).append(nl);
                totalTables += tablesCount;

                IShapeCollection shapes = worksheet.getShapes();
                int chartsCount = 0;
                for (ShapeBase shape : shapes) {
                    if (shape instanceof ChartBase)
                        chartsCount++;
                }
                output.append("Worksheet Charts Count: ").append(chartsCount).append(nl);
                totalCharts += chartsCount;

                int imagesCount = 0;
                for (PictureShape ignored : shapes.getImageShapes())
                    imagesCount++;
                output.append("Worksheet Images Count: ").append(imagesCount).append(nl);
                totalImages += imagesCount;

                int shapesCount = shapes.size();
                output.append("Worksheet Shapes Count: ").append(shapesCount).append(nl);
                totalShapes += shapesCount;
                output.append(nl);
            }

            output.append("WORKBOOK CELL DATA:").append(nl);
            output.append("-".repeat(35)).append(nl);
            output.append("Total Used Cells: ").append(totalUsedCells).append(nl);
            output.append(nl);

            output.append("WORKBOOK ELEMENTS:").append(nl);
            output.append("-".repeat(35)).append(nl);
            output.append(String.format("Tables: %,d", totalTables)).append(nl);
            output.append(String.format("Charts: %,d", totalCharts)).append(nl);
            output.append(String.format("Images: %,d", totalImages)).append(nl);
            output.append(String.format("Shapes: %,d", totalShapes)).append(nl);
        }
        return output.toString();
    }
}
