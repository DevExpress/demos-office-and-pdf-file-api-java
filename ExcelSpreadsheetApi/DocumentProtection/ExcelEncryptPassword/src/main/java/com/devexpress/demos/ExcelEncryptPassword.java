package com.devexpress.demos;

import com.devexpress.docs.office.EncryptionOptions;
import com.devexpress.docs.office.EncryptionType;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;

import java.io.*;

public class ExcelEncryptPassword {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelEncryptPassword.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Encrypted_Document.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;
    static final String PASSWORD = "demo-password";
    static final EncryptionType ENCRYPTION_TYPE = EncryptionType.STRONG;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelEncryptPassword.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = encryptDocumentWithPassword(inputResource, OUTPUT_FORMAT, PASSWORD, ENCRYPTION_TYPE);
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

    static ByteArrayOutputStream encryptDocumentWithPassword(InputStream inputStream, DocumentFormat outputFormat,
            String password, EncryptionType encryptionType) {
        try (Workbook workbook = new Workbook(inputStream)) {
            EncryptionOptions encryptionOptions = new EncryptionOptions(password, encryptionType);
            workbook.encrypt(encryptionOptions);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }
}
