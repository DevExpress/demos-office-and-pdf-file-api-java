package com.devexpress.demos;

import com.devexpress.docs.office.AxisPositionType;
import com.devexpress.docs.office.BarSeries;
import com.devexpress.docs.office.ChartAxisGroupType;
import com.devexpress.docs.office.ChartDataExpressionReference;
import com.devexpress.docs.office.ChartLineOptions;
import com.devexpress.docs.office.ChartTitle;
import com.devexpress.docs.office.ChartTitleOptions;
import com.devexpress.docs.office.LegendPositionType;
import com.devexpress.docs.office.LineSeries;
import com.devexpress.docs.office.LineStyle;
import com.devexpress.docs.office.Marker;
import com.devexpress.docs.office.MarkerStyle;
import com.devexpress.docs.office.SolidFill;
import com.devexpress.docs.office.TextArea;
import com.devexpress.docs.office.TrendLine;
import com.devexpress.docs.office.TrendLineType;
import com.devexpress.docs.spreadsheet.*;
import com.devexpress.system.drawing.Color;

import java.io.*;

public class ExcelCharts {

    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelCharts.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Chart_Document.xlsx";
    static final ChartOptions OPTIONS = new ChartOptions(
        true,                       // createChartSheet
        true,                       // showTrendline
        true,                       // showDataLabels
        true,                       // showAxisTitles
        true,                       // showGridLines
        true,                       // showLegend
        LegendPositionType.RIGHT);  // legendPosition
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream = generateDocumentWithChart(OPTIONS, OUTPUT_FORMAT);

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

    static ByteArrayOutputStream generateDocumentWithChart(ChartOptions options, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Chart Data");

            String[] months = { "January", "February", "March", "April", "May", "June" };
            int[] units = { 50, 100, 30, 104, 87, 150 };
            int[] transactions = { 900, 3000, 1200, 7000, 5100, 7500 };

            worksheet.get("A1").setValue(CellValue.fromText("Month"));
            worksheet.get("B1").setValue(CellValue.fromText("Units Sold"));
            worksheet.get("C1").setValue(CellValue.fromText("Total Transactions"));

            for (int i = 0; i < months.length; i++) {
                int row = i + 2;
                worksheet.get("A" + row).setValue(CellValue.fromText(months[i]));
                worksheet.get("B" + row).setValue(CellValue.fromNumeric(units[i]));
                worksheet.get("C" + row).setValue(CellValue.fromNumeric(transactions[i]));
            }

            ICellRange headerRange = worksheet.get("A1:C1");
            headerRange.applyFont(new FontFormat().withBold(true));
            headerRange.applyFill(new SolidFillFormat(new CellColor(Color.getLightGray())));

            ICellRange dataRange = worksheet.get("A1:C7");
            dataRange.applyBorders(new BorderFormat(new BorderLine(BorderLineStyle.THIN, new CellColor(Color.getBlack()))));
            dataRange.autoFitColumns();

            ChartDataExpressionReference monthsReference = worksheet.get("A2:A7").getExpressionReference();

            Chart chart = new Chart();

            BarSeries unitsSoldSeries = new BarSeries();
            unitsSoldSeries.setTextReference(worksheet.get("B1").getExpressionReference());
            unitsSoldSeries.setArguments(monthsReference);
            unitsSoldSeries.setValues(worksheet.get("B2:B7").getExpressionReference());

            if (options.showTrendline) {
                LineStyle trendLineStyle = new LineStyle();
                trendLineStyle.setFill(new SolidFill(Color.getRed()));

                TrendLine trendLine = new TrendLine();
                trendLine.setName("Units Sold Trend");
                trendLine.setType(TrendLineType.LINEAR);
                trendLine.setOutlineStyle(trendLineStyle);
                unitsSoldSeries.setTrendLine(trendLine);
            }

            unitsSoldSeries.getDataLabels().setShowValue(options.showDataLabels);
            chart.getSeries().add(unitsSoldSeries);

            Marker marker = new Marker();
            marker.setSymbol(MarkerStyle.CIRCLE);

            LineSeries totalTransactionsSeries = new LineSeries();
            totalTransactionsSeries.setTextReference(worksheet.get("C1").getExpressionReference());
            totalTransactionsSeries.setArguments(monthsReference);
            totalTransactionsSeries.setValues(worksheet.get("C2:C7").getExpressionReference());
            totalTransactionsSeries.setMarker(marker);
            totalTransactionsSeries.setAxisGroup(ChartAxisGroupType.SECONDARY);
            chart.getSeries().add(totalTransactionsSeries);

            if (options.createChartSheet) {
                workbook.getChartSheets().add(new ChartSheet("Chart Sheet", chart));
            } else {
                chart.setShapeAnchor(new TwoCellAnchor(0, 5, 30, 18));
                worksheet.getShapes().add(chart);
            }

            TextArea titleText = new TextArea("Example Chart");
            titleText.getParagraphs().get(0).getProperties().getTextProperties()
                .setFill(new SolidFill(Color.fromArgb(0x1D, 0x2B, 0x64)));
            chart.setTitle(new ChartTitle(titleText));

            if (options.showLegend)
                chart.getLegend().setPosition(options.legendPosition);
            else
                chart.setLegend(null);

            if (options.showAxisTitles) {
                chart.getArgumentAxis().setTitle(new ChartTitleOptions("Months"));
                chart.getValueAxis().setTitle(new ChartTitleOptions("Units"));
            }

            chart.getSecondaryArgumentAxis().setVisible(false);
            chart.getSecondaryValueAxis().setPosition(AxisPositionType.RIGHT);

            chart.getArgumentAxis().setMajorGridlines(options.showGridLines ? new ChartLineOptions() : null);
            chart.getValueAxis().setMajorGridlines(options.showGridLines ? new ChartLineOptions() : null);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    static class ChartOptions {
        final boolean createChartSheet;
        final boolean showTrendline;
        final boolean showDataLabels;
        final boolean showAxisTitles;
        final boolean showGridLines;
        final boolean showLegend;
        final LegendPositionType legendPosition;

        ChartOptions(boolean createChartSheet, boolean showTrendline, boolean showDataLabels, boolean showAxisTitles,
                boolean showGridLines, boolean showLegend, LegendPositionType legendPosition) {
            this.createChartSheet = createChartSheet;
            this.showTrendline = showTrendline;
            this.showDataLabels = showDataLabels;
            this.showAxisTitles = showAxisTitles;
            this.showGridLines = showGridLines;
            this.showLegend = showLegend;
            this.legendPosition = legendPosition;
        }
    }
}
