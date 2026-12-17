package com.devexpress.demos;

import com.devexpress.docs.office.DocumentCustomProperty;
import com.devexpress.docs.spreadsheet.DocumentProperties;
import com.devexpress.docs.spreadsheet.Workbook;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class ExcelMetadata {

    static final String INPUT_FILE_PATH = "SharedFiles/Spreadsheet/InvestmentPortfolio.xlsx";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelMetadata.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Document_Metadata.txt";
    static final boolean READ_DOCUMENT_PROPERTIES = true;
    static final boolean READ_CUSTOM_PROPERTIES = true;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final Instant UNSET_DATE = Instant.parse("0001-01-01T00:00:00Z");
    private static final String UNSET_DATE_TEXT = "0001-01-01 00:00:00";

    public static void main(String[] args) {
        try {
            String metadataText;
            try (InputStream inputResource = ExcelMetadata.class.getResourceAsStream("/" + INPUT_FILE_PATH)) {
                if (inputResource == null)
                    throw new FileNotFoundException("Resource not found: " + INPUT_FILE_PATH);
                metadataText = readDocumentPropertiesText(inputResource, READ_DOCUMENT_PROPERTIES, READ_CUSTOM_PROPERTIES);
            }

            File outputDirectory = new File(OUTPUT_DIRECTORY_NAME, OUTPUT_DIRECTORY_DEMO_NAME);
            outputDirectory.mkdirs();

            File outputFile = new File(outputDirectory, OUTPUT_FILE_NAME);

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                fos.write(metadataText.getBytes(StandardCharsets.UTF_8));
            }
            System.out.println("Created " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    static String readDocumentPropertiesText(InputStream inputStream, boolean readDocumentProperties, boolean readCustomProperties) {
        StringBuilder output = new StringBuilder();
        String nl = System.lineSeparator();
        try (Workbook workbook = new Workbook(inputStream)) {
            DocumentProperties documentProperties = workbook.getDocumentProperties();
            if (readDocumentProperties) {
                output.append("MAIN DOCUMENT PROPERTIES:").append(nl);
                output.append("-".repeat(30)).append(nl);
                appendProperty(output, "Application", nvl(documentProperties.getApplication()));
                appendProperty(output, "Author", nvl(documentProperties.getAuthor()));
                appendProperty(output, "Category", nvl(documentProperties.getCategory()));
                appendProperty(output, "Company", nvl(documentProperties.getCompany()));
                appendProperty(output, "Content Status", nvl(documentProperties.getContentStatus()));
                appendProperty(output, "Created Date", formatDate(documentProperties.getCreated()));
                appendProperty(output, "Description", nvl(documentProperties.getDescription()));
                appendProperty(output, "Document Revision", nvl(documentProperties.getDocumentRevision()));
                appendProperty(output, "Document Version", nvl(documentProperties.getDocumentVersion()));
                appendProperty(output, "Keywords", nvl(documentProperties.getKeywords()));
                appendProperty(output, "Last Modified By", nvl(documentProperties.getLastModifiedBy()));
                appendProperty(output, "Manager", nvl(documentProperties.getManager()));
                appendProperty(output, "Modified Date", formatDate(documentProperties.getModified()));
                appendProperty(output, "Printed Date", formatDate(documentProperties.getPrinted()));
                appendProperty(output, "Security", documentProperties.getSecurity());
                appendProperty(output, "Subject", nvl(documentProperties.getSubject()));
                appendProperty(output, "Title", nvl(documentProperties.getTitle()));
                appendProperty(output, "Version", nvl(documentProperties.getVersion()));
                output.append(nl);
            }
            if (readCustomProperties) {
                output.append("CUSTOM PROPERTIES:").append(nl);
                output.append("-".repeat(30)).append(nl);
                boolean hasCustomProperties = false;
                for (Map.Entry<String, DocumentCustomProperty> entry : documentProperties.getCustomProperties().entrySet()) {
                    hasCustomProperties = true;
                    DocumentCustomProperty value = entry.getValue();
                    output.append(entry.getKey()).append(": ").append(value.getValue())
                        .append(" (").append(value.getType()).append(")").append(nl);
                }
                if (!hasCustomProperties)
                    output.append("No custom properties found.").append(nl);
                output.append(nl);
            }
        }
        return output.toString();
    }

    static void appendProperty(StringBuilder output, String name, Object value) {
        output.append(name).append(": ").append(value).append(System.lineSeparator());
    }

    private static String formatDate(Instant value) {
        if (value == null || value.equals(UNSET_DATE))
            return UNSET_DATE_TEXT;
        return DATE_FORMAT.format(value.atZone(ZoneId.systemDefault()));
    }

    static String nvl(String s) {
        return s != null ? s : "";
    }
}
