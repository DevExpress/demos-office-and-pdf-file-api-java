package com.devexpress.demos;

import com.devexpress.docs.SecurityLoadingLimitExceededException;
import com.devexpress.docs.office.ISecurityLoadingHandler;
import com.devexpress.docs.office.RestrictedHyperlinkRemovalMode;
import com.devexpress.docs.office.SecurityLimitAction;
import com.devexpress.docs.office.SecurityLimitExceededParams;
import com.devexpress.docs.office.SecurityOptionsViolationParams;
import com.devexpress.docs.office.SecurityViolationAction;
import com.devexpress.docs.spreadsheet.DocumentFormat;
import com.devexpress.docs.spreadsheet.LoadOptions;
import com.devexpress.docs.spreadsheet.Workbook;
import com.devexpress.docs.spreadsheet.WorkbookSecurityLoadingLimits;
import com.devexpress.docs.spreadsheet.WorkbookSecurityLoadingOptions;

import java.io.*;

public class ExcelSecureDocumentLoading {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelSecureDocumentLoading.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Secure_Document.xlsx";
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    static final int MAX_WORKSHEET_COUNT = 10;
    static final int MAX_SHEET_ROW_COUNT = 100;
    static final long MAX_SHEET_CELL_COUNT = 500;
    static final int MAX_CHART_COUNT = 10;
    static final long MAX_FILE_SIZE = 5 * 1024 * 1024;
    static final long MAX_XML_ELEMENT_COUNT = 1000;
    static final int MAX_XML_ELEMENT_DEPTH = 10;

    static final boolean REMOVE_ACTIVEX_CONTENT = true;
    static final boolean REMOVE_CUSTOM_XML_PARTS = true;
    static final boolean REMOVE_EXTERNAL_CONNECTIONS = true;
    static final boolean REMOVE_EXTERNAL_WORKBOOKS = true;
    static final boolean REMOVE_EXTERNAL_IMAGES = true;
    static final boolean REMOVE_MACROS = true;
    static final boolean REMOVE_OLE_OBJECTS = true;
    static final boolean REMOVE_PIVOT_CACHES = true;
    static final boolean REMOVE_RESTRICTED_FORMULAS = true;
    static final RestrictedHyperlinkRemovalMode RESTRICTED_HYPERLINK_REMOVAL_MODE = RestrictedHyperlinkRemovalMode.URI_ONLY;

    record WorkbookLoadResult(ByteArrayOutputStream outputStream, String errorMessage) {}

    public static void main(String[] args) {
        try {
            WorkbookLoadResult loadResult;
            try (InputStream inputResource = ExcelSecureDocumentLoading.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                loadResult = tryLoadDocument(inputResource, createWorkbookSecurityLoadingLimits(),
                    createWorkbookSecurityLoadingOptions(), OUTPUT_FORMAT);
            }

            String loadErrorMessage = loadResult.errorMessage();
            if (loadErrorMessage != null && !loadErrorMessage.isEmpty())
                throw new IllegalStateException(loadErrorMessage);

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, OUTPUT_FILE_NAME);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                loadResult.outputStream().writeTo(fos);
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static WorkbookSecurityLoadingLimits createWorkbookSecurityLoadingLimits() {
        WorkbookSecurityLoadingLimits limits = new WorkbookSecurityLoadingLimits();
        limits.setMaxChartCount(MAX_CHART_COUNT);
        limits.setMaxFileSize(MAX_FILE_SIZE);
        limits.setMaxSheetCellCount(MAX_SHEET_CELL_COUNT);
        limits.setMaxSheetRowCount(MAX_SHEET_ROW_COUNT);
        limits.setMaxWorksheetCount(MAX_WORKSHEET_COUNT);
        limits.setMaxXmlElementCount(MAX_XML_ELEMENT_COUNT);
        limits.setMaxXmlElementDepth(MAX_XML_ELEMENT_DEPTH);
        return limits;
    }

    static WorkbookSecurityLoadingOptions createWorkbookSecurityLoadingOptions() {
        WorkbookSecurityLoadingOptions options = new WorkbookSecurityLoadingOptions();
        options.setRemoveActiveXContent(REMOVE_ACTIVEX_CONTENT);
        options.setRemoveCustomXMLParts(REMOVE_CUSTOM_XML_PARTS);
        options.setRemoveExternalConnections(REMOVE_EXTERNAL_CONNECTIONS);
        options.setRemoveExternalWorkbooks(REMOVE_EXTERNAL_WORKBOOKS);
        options.setRemoveExternalImages(REMOVE_EXTERNAL_IMAGES);
        options.setRemoveMacros(REMOVE_MACROS);
        options.setRemoveOleObjects(REMOVE_OLE_OBJECTS);
        options.setRemovePivotCaches(REMOVE_PIVOT_CACHES);
        options.setRemoveRestrictedFormulas(REMOVE_RESTRICTED_FORMULAS);
        options.setRestrictedHyperlinkRemovalMode(RESTRICTED_HYPERLINK_REMOVAL_MODE);
        return options;
    }

    static WorkbookLoadResult tryLoadDocument(InputStream inputStream, WorkbookSecurityLoadingLimits securityLoadingLimits,
            WorkbookSecurityLoadingOptions securityLoadingOptions, DocumentFormat outputFormat) {
        LoadOptions loadOptions = new LoadOptions();
        loadOptions.setSecurityLoadingHandler(new WorkbookSecurityLoadingHandler());
        loadOptions.setSecurityLoadingOptions(securityLoadingOptions);
        loadOptions.setSecurityLoadingLimits(securityLoadingLimits);

        try (Workbook workbook = new Workbook(inputStream, loadOptions)) {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.save(outputStream, outputFormat);
            return new WorkbookLoadResult(outputStream, "");
        } catch (SecurityLoadingLimitExceededException limitExceededException) {
            return new WorkbookLoadResult(new ByteArrayOutputStream(), limitExceededException.getMessage());
        }
    }

    static class WorkbookSecurityLoadingHandler implements ISecurityLoadingHandler {
        @Override
        public SecurityLimitAction handleLimitExceeded(SecurityLimitExceededParams parameters) {
            return SecurityLimitAction.THROW;
        }

        @Override
        public SecurityViolationAction handleOptionsViolation(SecurityOptionsViolationParams parameters) {
            return SecurityViolationAction.REMOVE;
        }
    }
}
