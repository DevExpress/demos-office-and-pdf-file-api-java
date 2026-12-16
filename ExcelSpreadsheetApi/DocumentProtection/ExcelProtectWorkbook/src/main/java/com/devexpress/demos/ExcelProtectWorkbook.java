package com.devexpress.demos;

import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.WorkbookProtectionMode;
import com.devexpress.docs.spreadsheet.WorkbookProtectionOptions;

import java.io.*;

public class ExcelProtectWorkbook {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelProtectWorkbook.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Protected_Document.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;
    static final String WORKBOOK_PASSWORD = "demo-password";
    static final boolean LOCK_STRUCTURE = true;
    static final boolean LOCK_WINDOWS = true;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelProtectWorkbook.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = protectWorkbookWithPassword(inputResource, OUTPUT_FORMAT, WORKBOOK_PASSWORD, LOCK_STRUCTURE, LOCK_WINDOWS);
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

    static ByteArrayOutputStream protectWorkbookWithPassword(InputStream inputStream, DocumentFormat outputFormat,
            String workbookPassword, boolean lockStructure, boolean lockWindows) {
        try (Workbook workbook = new Workbook(inputStream)) {
            if (workbook.getProtectionMode() == WorkbookProtectionMode.NONE) {
                WorkbookProtectionOptions protectionOptions = new WorkbookProtectionOptions(workbookPassword);
                protectionOptions.setLockStructure(lockStructure);
                protectionOptions.setLockWindows(lockWindows);
                protectionOptions.setRequirePasswordToModify(true);
                workbook.protect(protectionOptions);
            }

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
