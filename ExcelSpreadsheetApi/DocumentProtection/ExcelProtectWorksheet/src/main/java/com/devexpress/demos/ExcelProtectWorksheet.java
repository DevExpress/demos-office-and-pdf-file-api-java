package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.IWorksheetCollection;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.WorksheetProtectionOptions;
import com.devexpress.docs.spreadsheet.WorksheetProtectionPermissions;

import java.io.*;
import java.util.List;

public class ExcelProtectWorksheet {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelProtectWorksheet.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Protected_Document.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;
    static final String WORKSHEET_PASSWORD = "demo-password";
    static final int[] WORKSHEET_INDEXES = { 0, 1 };
    static final List<WorksheetProtectionPermissions> SELECTED_WORKSHEET_PROTECTION_PERMISSIONS = List.of(
        WorksheetProtectionPermissions.SELECT_LOCKED_CELLS,
        WorksheetProtectionPermissions.SELECT_UNLOCKED_CELLS
    );

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelProtectWorksheet.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = protectWorksheetWithPassword(inputResource, OUTPUT_FORMAT, WORKSHEET_PASSWORD,
                    WORKSHEET_INDEXES, SELECTED_WORKSHEET_PROTECTION_PERMISSIONS);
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

    static ByteArrayOutputStream protectWorksheetWithPassword(InputStream inputStream, DocumentFormat outputFormat,
            String worksheetPassword, int[] worksheetIndexes, Iterable<WorksheetProtectionPermissions> worksheetProtectionPermissions) {
        try (Workbook workbook = new Workbook(inputStream)) {
            int permissions = WorksheetProtectionPermissions.NONE.getValue();
            for (WorksheetProtectionPermissions value : worksheetProtectionPermissions)
                permissions |= value.getValue();

            WorksheetProtectionOptions protectionOptions = new WorksheetProtectionOptions(worksheetPassword);
            protectionOptions.setPermissions(WorksheetProtectionPermissions.fromValue(permissions));

            IWorksheetCollection worksheets = workbook.getWorksheets();
            int worksheetCount = worksheets.getCount();
            for (int index : worksheetIndexes) {
                if (index < worksheetCount)
                    worksheets.get(index).protect(protectionOptions);
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
