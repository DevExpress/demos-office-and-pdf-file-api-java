package com.devexpress.demos;

import com.devexpress.docs.office.HiddenContentSanitizeMode;
import com.devexpress.docs.office.InvisibleContentSanitizeMode;
import com.devexpress.docs.office.MetadataRemovalScope;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.WorkbookInspectOptions;
import com.devexpress.docs.spreadsheet.WorkbookInspectResult;
import com.devexpress.docs.spreadsheet.WorkbookSanitizeOptions;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class ExcelInspectAndSanitize {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final InspectOperationType OPERATION = InspectOperationType.INSPECT;
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelInspectAndSanitize.class.getSimpleName();
    static final String INSPECT_OUTPUT_FILE_NAME = "Inspection_Log.txt";
    static final String SANITIZE_OUTPUT_FILE_NAME = "Sanitized_Document.xlsx";
    static final DocumentFormat SANITIZE_OUTPUT_FORMAT = DocumentFormat.XLSX;

    static final boolean REMOVE_HIDDEN_ROWS = true;
    static final boolean REMOVE_HIDDEN_COLUMNS = true;
    static final boolean REMOVE_HIDDEN_SHEETS = true;
    static final boolean REMOVE_INVISIBLE_CELL_TEXT = true;
    static final boolean REMOVE_METADATA = true;
    static final boolean REMOVE_COMMENTS = true;
    static final boolean REMOVE_CUSTOM_XML_PARTS = true;
    static final boolean REMOVE_ACTIVEX_CONTENT = true;
    static final boolean REMOVE_MACROS = true;
    static final boolean REMOVE_OLE_OBJECTS = true;
    static final boolean REMOVE_THREADED_COMMENTS = true;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream inputResource = ExcelInspectAndSanitize.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                outputStream = OPERATION == InspectOperationType.INSPECT
                    ? createInspectionLog(inputResource)
                    : sanitizeWorkbook(inputResource, SANITIZE_OUTPUT_FORMAT, createWorkbookSanitizeOptions());
            }

            String outputFileName = OPERATION == InspectOperationType.INSPECT ? INSPECT_OUTPUT_FILE_NAME : SANITIZE_OUTPUT_FILE_NAME;

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, outputFileName);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                outputStream.writeTo(fos);
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static WorkbookSanitizeOptions createWorkbookSanitizeOptions() {
        WorkbookSanitizeOptions sanitizeOptions = new WorkbookSanitizeOptions();
        sanitizeOptions.setHiddenColumns(REMOVE_HIDDEN_COLUMNS ? HiddenContentSanitizeMode.REMOVE : HiddenContentSanitizeMode.IGNORE);
        sanitizeOptions.setHiddenRows(REMOVE_HIDDEN_ROWS ? HiddenContentSanitizeMode.REMOVE : HiddenContentSanitizeMode.IGNORE);
        sanitizeOptions.setHiddenSheets(REMOVE_HIDDEN_SHEETS ? HiddenContentSanitizeMode.REMOVE : HiddenContentSanitizeMode.IGNORE);
        sanitizeOptions.setInvisibleCellText(REMOVE_INVISIBLE_CELL_TEXT ? InvisibleContentSanitizeMode.REMOVE : InvisibleContentSanitizeMode.IGNORE);
        sanitizeOptions.setRemoveMacros(REMOVE_MACROS);
        sanitizeOptions.setRemoveActiveXContent(REMOVE_ACTIVEX_CONTENT);
        sanitizeOptions.setRemoveOleObjects(REMOVE_OLE_OBJECTS);
        sanitizeOptions.setRemoveThreadedComments(REMOVE_THREADED_COMMENTS);
        sanitizeOptions.setRemoveComments(REMOVE_COMMENTS);
        sanitizeOptions.setRemoveCustomXmlParts(REMOVE_CUSTOM_XML_PARTS);
        sanitizeOptions.setMetadata(REMOVE_METADATA ? MetadataRemovalScope.ALL : MetadataRemovalScope.NONE);
        return sanitizeOptions;
    }

    static ByteArrayOutputStream createInspectionLog(InputStream inputStream) {
        String inspectionResult = inspectWorkbook(inputStream, WorkbookInspectOptions.ALL);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        outputStream.writeBytes(inspectionResult.getBytes(StandardCharsets.UTF_8));
        return outputStream;
    }

    static String inspectWorkbook(InputStream inputStream, WorkbookInspectOptions inspectOptions) {
        try (Workbook workbook = new Workbook(inputStream)) {
            StringBuilder output = new StringBuilder();
            String nl = System.lineSeparator();
            WorkbookInspectResult inspectResult = workbook.inspect(inspectOptions);
            if (inspectResult.getContentTypes().isEmpty()) {
                output.append("No issues found.").append(nl);
            } else {
                output.append("Document contains the following hidden/sensitive content:").append(nl);
                output.append(inspectResult.getContentTypes().stream()
                    .map(Object::toString)
                    .collect(Collectors.joining(nl)))
                    .append(nl);
            }
            return output.toString();
        }
    }

    static ByteArrayOutputStream sanitizeWorkbook(InputStream inputStream, DocumentFormat outputFormat, WorkbookSanitizeOptions sanitizeOptions) {
        try (Workbook workbook = new Workbook(inputStream)) {
            if (sanitizeOptions == null) {
                WorkbookInspectResult inspectResult = workbook.inspect();
                sanitizeOptions = inspectResult.createSanitizeOptions();
            }

            workbook.sanitize(sanitizeOptions);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return outputStream;
        }
    }

    enum InspectOperationType {
        INSPECT,
        SANITIZE
    }
}
