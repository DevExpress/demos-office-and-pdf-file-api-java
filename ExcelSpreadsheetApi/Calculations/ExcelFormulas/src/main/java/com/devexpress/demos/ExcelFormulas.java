package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.*;
import com.devexpress.system.drawing.Color;

import java.io.*;

public class ExcelFormulas {

    enum FormulaType {
        REFERENCES_IN_FORMULAS,
        NAMED_RANGES_IN_FORMULAS,
        CREATE_NAMED_FORMULAS,
        FUNCTIONS_IN_FORMULAS,
        CREATE_SHARED_FORMULAS,
        CREATE_ARRAY_FORMULAS
    }

    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelFormulas.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Formulas.xlsx";
    static final FormulaType SELECTED_FORMULA_TYPE = FormulaType.REFERENCES_IN_FORMULAS;
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            switch (SELECTED_FORMULA_TYPE) {
                case NAMED_RANGES_IN_FORMULAS:
                    outputStream = addFormulaWithNamedRange("myRange", OUTPUT_FORMAT);
                    break;
                case CREATE_NAMED_FORMULAS:
                    outputStream = createNamedFormulas("Range_Sum", "Range_DoubleSum", OUTPUT_FORMAT);
                    break;
                case FUNCTIONS_IN_FORMULAS:
                    outputStream = addFormulasWithFunctions(OUTPUT_FORMAT);
                    break;
                case CREATE_SHARED_FORMULAS:
                    outputStream = createSharedFormulas(OUTPUT_FORMAT);
                    break;
                case CREATE_ARRAY_FORMULAS:
                    outputStream = createArrayFormulas(OUTPUT_FORMAT);
                    break;
                case REFERENCES_IN_FORMULAS:
                default:
                    outputStream = addFormulasWithCellReferences(OUTPUT_FORMAT);
                    break;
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

    static ByteArrayOutputStream addFormulasWithCellReferences(DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet dataWorksheet = workbook.getWorksheets().get(0);
            dataWorksheet.setName("Data");

            Worksheet formulasWorksheet = new Worksheet("Data And Formulas");
            workbook.getWorksheets().add(formulasWorksheet);

            setText(dataWorksheet, "A1", "Value 1");
            setText(dataWorksheet, "B1", "Value 2");
            setText(dataWorksheet, "C1", "Value 3");

            setNumber(dataWorksheet, "A2", 10);
            setNumber(dataWorksheet, "B2", 20);
            setNumber(dataWorksheet, "C2", 30);

            setText(formulasWorksheet, "A1", "Value 1");
            setText(formulasWorksheet, "B1", "Value 2");
            setText(formulasWorksheet, "C1", "Value 3");

            setNumber(formulasWorksheet, "A2", 10);
            setNumber(formulasWorksheet, "B2", 20);
            setNumber(formulasWorksheet, "C2", 30);

            setText(formulasWorksheet, "F1", "Formula");
            setText(formulasWorksheet, "G1", "Value");

            setText(formulasWorksheet, "E2", "A1 Relative References");
            setFormulaWithText(formulasWorksheet, "F2", "G2", "=A2+B2");

            setText(formulasWorksheet, "E3", "A1 Absolute References");
            setFormulaWithText(formulasWorksheet, "F3", "G3", "=$A$2");

            setText(formulasWorksheet, "E4", "A1 Mixed References");
            setFormulaWithText(formulasWorksheet, "F4", "G4", "=A$2");

            setText(formulasWorksheet, "E5", "Cross-Worksheet References");
            setFormulaWithText(formulasWorksheet, "F5", "G5", "=Data!A2 + Data!B2");

            setText(formulasWorksheet, "E6", "3D References");
            setFormulaWithText(formulasWorksheet, "F6", "G6", "=SUM('Data:Data And Formulas'!A2:C2)");

            workbook.calculate();

            formulasWorksheet.get("E:G").autoFitColumns();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream addFormulaWithNamedRange(String rangeName, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet formulasWorksheet = workbook.getWorksheets().get(0);
            formulasWorksheet.setName("Named Range In Formula");

            setText(formulasWorksheet, "B1", rangeName + ":");

            ICellRange range = formulasWorksheet.get("A2:C5");

            range.setValue(CellValue.fromNumeric(2));

            workbook.getDefinedNames().add(rangeName, range);

            range.applyBorders(new BorderFormat(new BorderLine(BorderLineStyle.THIN, new CellColor(Color.getBlack()))));

            String formula = "=SUM(" + rangeName + ")";
            setText(formulasWorksheet, "E1", "Formula");
            setText(formulasWorksheet, "F1", "Value");
            setFormulaWithText(formulasWorksheet, "E2", "F2", formula);

            workbook.calculate();

            formulasWorksheet.get("E:F").autoFitColumns();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream createNamedFormulas(String formulaName1, String formulaName2, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet1 = workbook.getWorksheets().get(0);
            worksheet1.setName("Data");

            Worksheet worksheet2 = new Worksheet("Formulas");
            workbook.getWorksheets().add(worksheet2);
            setText(worksheet2, "A1", "Formula");
            setText(worksheet2, "B1", "Value");

            ICellRange range = worksheet1.get("A1:C3");

            range.setValue(CellValue.fromNumeric(2));

            worksheet1.getDefinedNames().add(formulaName1, "=SUM(Data!$A$1:$C$3)");

            workbook.getDefinedNames().add(formulaName2, "=2*Data!" + formulaName1);

            setFormulaWithText(worksheet2, "A2", "B2", "=Data!" + formulaName1);

            setFormulaWithText(worksheet2, "A3", "B3", "=" + formulaName2);

            setFormulaWithText(worksheet2, "A4", "B4", "=" + formulaName2 + " + 100");

            workbook.calculate();

            worksheet2.get("A:B").autoFitColumns();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream addFormulasWithFunctions(DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Functions In Formulas");

            setText(worksheet, "A1", "Data");
            setText(worksheet, "B1", "Formula");
            setText(worksheet, "C1", "Value");

            setNumber(worksheet, "A2", 15);
            setFormulaWithText(worksheet, "B2", "C2", "=IF(A2<10, \"Normal\", \"Excess\")");

            setNumber(worksheet, "A3", 3);
            setFormulaWithText(worksheet, "B3", "C3", "=AVERAGE(A2:A7)");

            setNumber(worksheet, "A4", 3);
            setFormulaWithText(worksheet, "B4", "C4", "=SUM(A3:A5,A6,100)");

            setNumber(worksheet, "A5", 3);
            setFormulaWithText(worksheet, "B5", "C5", "=ROUND(SUM(A6,A7),2)");

            setNumber(worksheet, "A6", 20);
            setFormulaWithText(worksheet, "B6", "C6", "=Today()");
            worksheet.getCells().get("C6").getFormat().setNumberFormat(new NumberFormat("m/d/yy"));

            setNumber(worksheet, "A7", 15.12345);
            setFormulaWithText(worksheet, "B7", "C7", "=UPPER(\"formula\")");

            workbook.calculate();

            worksheet.get("A:C").autoFitColumns();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream createSharedFormulas(DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Shared Formulas");

            setText(worksheet, "A1", "Values");
            setNumber(worksheet, "A2", 1);

            worksheet.get("A3:A11").setFormula("=SUM(A2+1)");

            workbook.calculate();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream createArrayFormulas(DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet1 = workbook.getWorksheets().get(0);
            worksheet1.setName("Legacy Array Formulas");

            setText(worksheet1, "A1", "Value 1");
            setText(worksheet1, "B1", "Value 2");
            setText(worksheet1, "D1", "Array Formula");
            setText(worksheet1, "E1", "Value");

            ICellRange range = worksheet1.get("A2:B2");
            range.setValue(CellValue.fromNumeric(2));

            range = worksheet1.get("A3:B3");
            range.setValue(CellValue.fromNumeric(3));

            range = worksheet1.get("A4:B4");
            range.setValue(CellValue.fromNumeric(4));

            setText(worksheet1, "D2", "=A2:A4*B2:B4");
            worksheet1.get("E2:E4").setArrayFormula("=A2:A4*B2:B4");

            Worksheet worksheet2 = new Worksheet("Dynamic Array Formulas");
            workbook.getWorksheets().add(worksheet2);
            worksheet2.getCells().get("A1").setDynamicArrayFormula("={\"Red\",\"Green\",\"Orange\",\"Blue\"}");
            worksheet2.getDynamicArrayFormulas().add(new DynamicArrayFormula(worksheet2.get("A2"), "=LEN(A1:D1)"));

            workbook.calculate();

            worksheet1.get("A:E").autoFitColumns();

            return createOutputStream(workbook, outputFormat);
        }
    }

    static void setFormulaWithText(Worksheet worksheet, String textReference, String formulaReference, String formula) {
        setText(worksheet, textReference, formula);
        worksheet.getCells().get(formulaReference).setFormula(formula);
    }

    static void setText(Worksheet worksheet, String reference, String value) {
        worksheet.getCells().get(reference).setValue(CellValue.fromText(value));
    }

    static void setNumber(Worksheet worksheet, String reference, double value) {
        worksheet.getCells().get(reference).setValue(CellValue.fromNumeric(value));
    }

    static ByteArrayOutputStream createOutputStream(Workbook workbook, DocumentFormat outputFormat) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.save(outputStream, outputFormat);
        return outputStream;
    }
}
