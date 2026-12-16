# DevExpress Office & PDF File API for Java: Demos

[DevExpress Office & PDF File API for Java](https://www.devexpress.com/products/java/office-pdf-file-api/) allows you to create, modify, and export Excel spreadsheets, PowerPoint presentations, PDF files, and barcodes.

This repository contains sample console applications. Each project is a standalone Java application that demonstrates a specific API task. Use a demo project as a starting point for your own application.

> [!Note]
> DevExpress Office & PDF File API for Java is currently available as a Community Technology Preview (CTP). 

## Included Demos

### PDF Document API for Java
 
| Demo | Description | Project |
|------|-------------|--------|
| PDF Generate Invoice | Generates an accessible (tagged) invoice PDF document and attaches ZUGFeRD e-invoice XML data. | [PdfGenerateInvoice.java](PdfDocumentApi/GenerateDocument/PdfGenerateInvoice/src/main/java/com/devexpress/demos/PdfGenerateInvoice.java) |
| PDF Export To Image | Exports PDF document pages to image files at a specified resolution. | [PdfExportToImage.java](PdfDocumentApi/DocumentConversion/PdfExportToImage/src/main/java/com/devexpress/demos/PdfExportToImage.java) |
| PDF Convert To Conformance | Converts a PDF document to PDF/A and reports compliance issues. | [PdfConvertToConformance.java](PdfDocumentApi/DocumentConversion/PdfConvertToConformance/src/main/java/com/devexpress/demos/PdfConvertToConformance.java) |
| PDF Create Form | Creates an interactive PDF form with text box, radio button, and combo box fields and imports form data from an XML file. | [PdfCreateForm.java](PdfDocumentApi/Forms/PdfCreateForm/src/main/java/com/devexpress/demos/PdfCreateForm.java) |
| PDF Remove Flatten Form | Flattens or removes all or selected form fields in a PDF document. | [PdfRemoveFlattenForm.java](PdfDocumentApi/Forms/PdfRemoveFlattenForm/src/main/java/com/devexpress/demos/PdfRemoveFlattenForm.java) |
| PDF Annotations | Adds link, free text, rubber stamp, and sticky note annotations to a PDF document and then flattens or removes all annotations. | [PdfAnnotations.java](PdfDocumentApi/DocumentElements/PdfAnnotations/src/main/java/com/devexpress/demos/PdfAnnotations.java) |
| PDF Attachments | Attaches a file to a PDF document. | [PdfAttachments.java](PdfDocumentApi/DocumentElements/PdfAttachments/src/main/java/com/devexpress/demos/PdfAttachments.java) |
| PDF Bookmarks | Adds a bookmark for each page of a PDF document and then removes all bookmarks. | [PdfBookmarks.java](PdfDocumentApi/DocumentElements/PdfBookmarks/src/main/java/com/devexpress/demos/PdfBookmarks.java) |
| PDF Apply Watermark | Applies a text watermark to all PDF pages. | [PdfApplyWatermark.java](PdfDocumentApi/DocumentProtection/PdfApplyWatermark/src/main/java/com/devexpress/demos/PdfApplyWatermark.java) |
| PDF Encrypt Password | Encrypts a PDF document with owner and user passwords (AES-256) and specifies document permissions. | [PdfEncryptPassword.java](PdfDocumentApi/DocumentProtection/PdfEncryptPassword/src/main/java/com/devexpress/demos/PdfEncryptPassword.java) |
| PDF Redaction | Finds and redacts text in a PDF document. | [PdfRedaction.java](PdfDocumentApi/DocumentProtection/PdfRedaction/src/main/java/com/devexpress/demos/PdfRedaction.java) |
| PDF Digital Signature | Signs a PDF document with a certificate and adds a visible, timestamped signature. | [PdfDigitalSignature.java](PdfDocumentApi/DocumentProtection/PdfDigitalSignature/src/main/java/com/devexpress/demos/PdfDigitalSignature.java) |
| PDF Validate Signature | Validates digital signatures, certificates, timestamps, and revocation status in a PDF document. | [PdfValidateSignature.java](PdfDocumentApi/DocumentProtection/PdfValidateSignature/src/main/java/com/devexpress/demos/PdfValidateSignature.java) |
| PDF Merge Documents | Merges multiple PDF documents into a single file. | [PdfMergeDocuments.java](PdfDocumentApi/MergeSplit/PdfMergeDocuments/src/main/java/com/devexpress/demos/PdfMergeDocuments.java) |
| PDF Split Documents | Saves each page of a PDF document to a separate file. | [PdfSplitDocuments.java](PdfDocumentApi/MergeSplit/PdfSplitDocuments/src/main/java/com/devexpress/demos/PdfSplitDocuments.java) |
| PDF Manage Pages | Adds, deletes, or duplicates pages in a PDF document. | [PdfManagePages.java](PdfDocumentApi/ManagePages/PdfManagePages/src/main/java/com/devexpress/demos/PdfManagePages.java) | 
| PDF Clear Pages | Clears text, images, graphics, and annotations from PDF pages. | [PdfClearPages.java](PdfDocumentApi/ManagePages/PdfClearPages/src/main/java/com/devexpress/demos/PdfClearPages.java) | 
| PDF Extract Images | Extracts images from a PDF document. | [PdfExtractImages.java](PdfDocumentApi/SearchExtract/PdfExtractImages/src/main/java/com/devexpress/demos/PdfExtractImages.java) | 
| PDF Find Highlight | Finds text in a PDF document and highlights matches. | [PdfFindHighlight.java](PdfDocumentApi/SearchExtract/PdfFindHighlight/src/main/java/com/devexpress/demos/PdfFindHighlight.java) |
| PDF XMP Metadata | Reads, removes, or adds XMP metadata in a PDF document. | [PdfXMPMetadata.java](PdfDocumentApi/SearchExtract/PdfXMPMetadata/src/main/java/com/devexpress/demos/PdfXMPMetadata.java) |

### Presentation API for Java

| Demo | Description | Project |
|------|-------------|--------|
| Presentation To Image | Exports presentation slides to image files. | [PresentationToImage.java](PowerPointPresentationApi/DocumentConversion/PresentationToImage/src/main/java/com/devexpress/demos/PresentationToImage.java) | 
| Presentation To PDF | Exports a PowerPoint presentation to PDF. | [PresentationToPdf.java](PowerPointPresentationApi/DocumentConversion/PresentationToPdf/src/main/java/com/devexpress/demos/PresentationToPdf.java) | 
| Presentation To Presentation | Saves a presentation in the specified format. | [PresentationToPresentation.java](PowerPointPresentationApi/DocumentConversion/PresentationToPresentation/src/main/java/com/devexpress/demos/PresentationToPresentation.java) | 
| Presentation Encrypt Password | Protects a presentation with password encryption. | [PresentationEncryptPassword.java](PowerPointPresentationApi/DocumentProtection/PresentationEncryptPassword/src/main/java/com/devexpress/demos/PresentationEncryptPassword.java) |
| Presentation Inspect And Sanitize | Detects or removes hidden and sensitive content (for instance, macros, comments, metadata, and hidden slides) in a presentation. | [PresentationInspectAndSanitize.java](PowerPointPresentationApi/DocumentProtection/PresentationInspectAndSanitize/src/main/java/com/devexpress/demos/PresentationInspectAndSanitize.java) |
| Presentation Secure Document Loading | Loads a presentation with size and structure limits and strips unsafe content such as macros, OLE objects, and external images. | [PresentationSecureDocumentLoading.java](PowerPointPresentationApi/DocumentProtection/PresentationSecureDocumentLoading/src/main/java/com/devexpress/demos/PresentationSecureDocumentLoading.java) |
| Presentation Notes | Adds or updates speaker notes on a slide, or clears all notes in a presentation. | [PresentationNotes.java](PowerPointPresentationApi/DocumentElements/PresentationNotes/src/main/java/com/devexpress/demos/PresentationNotes.java) | 
| Presentation Charts | Adds a bar and line combination chart with a trend line and secondary axis to a presentation. | [PresentationCharts.java](PowerPointPresentationApi/DocumentElements/PresentationCharts/src/main/java/com/devexpress/demos/PresentationCharts.java) |
| Presentation Shapes | Adds a picture, text box, shape, or shape group to a presentation slide. | [PresentationShapes.java](PowerPointPresentationApi/DocumentElements/PresentationShapes/src/main/java/com/devexpress/demos/PresentationShapes.java) |
| Presentation Tables | Adds a table to a presentation slide and applies a predefined table style. | [PresentationTables.java](PowerPointPresentationApi/DocumentElements/PresentationTables/src/main/java/com/devexpress/demos/PresentationTables.java) | 
| Presentation Merge | Merges multiple PowerPoint presentations into a single file. | [PresentationMerge.java](PowerPointPresentationApi/MergeSplit/PresentationMerge/src/main/java/com/devexpress/demos/PresentationMerge.java) |
| Presentation Split | Extracts selected slides from a PowerPoint presentation into separate files. | [PresentationSplit.java](PowerPointPresentationApi/MergeSplit/PresentationSplit/src/main/java/com/devexpress/demos/PresentationSplit.java) |
| Presentation Extract Images | Extracts images from presentation slides. | [PresentationExtractImages.java](PowerPointPresentationApi/SearchExtract/PresentationExtractImages/src/main/java/com/devexpress/demos/PresentationExtractImages.java) |
| Presentation Extract Text | Extracts text from a PowerPoint presentation. | [PresentationExtractText.java](PowerPointPresentationApi/SearchExtract/PresentationExtractText/src/main/java/com/devexpress/demos/PresentationExtractText.java) |
| Presentation Find Replace | Finds text in a PowerPoint presentation and replaces, removes, or highlights search results. | [PresentationFindReplace.java](PowerPointPresentationApi/SearchExtract/PresentationFindReplace/src/main/java/com/devexpress/demos/PresentationFindReplace.java) |
| Presentation Metadata | Reads document and custom properties of a presentation. | [PresentationMetadata.java](PowerPointPresentationApi/SearchExtract/PresentationMetadata/src/main/java/com/devexpress/demos/PresentationMetadata.java) |

### Spreadsheet Document API for Java

| Demo | Description | Project |
|------|-------------|--------|
| Excel Calculate Workbook | Calculates formulas in a workbook and exports the result to PDF. | [ExcelCalculateWorkbook.java](ExcelSpreadsheetApi/Calculations/ExcelCalculateWorkbook/src/main/java/com/devexpress/demos/ExcelCalculateWorkbook.java) |
| Excel Formulas | Creates formulas with cell references, named ranges, named formulas, functions, shared formulas, or array formulas. | [ExcelFormulas.java](ExcelSpreadsheetApi/Calculations/ExcelFormulas/src/main/java/com/devexpress/demos/ExcelFormulas.java) |
| Excel To Excel | Converts a workbook to another Excel format. | [ExcelToExcel.java](ExcelSpreadsheetApi/DocumentConversion/ExcelToExcel/src/main/java/com/devexpress/demos/ExcelToExcel.java) |
| Excel To PDF | Exports a workbook to PDF with custom document properties and optional PDF/A or PDF/UA compliance. | [ExcelToPdf.java](ExcelSpreadsheetApi/DocumentConversion/ExcelToPdf/src/main/java/com/devexpress/demos/ExcelToPdf.java) |
| Excel Charts | Adds a bar and line combination chart with a trend line and secondary axis to a chart sheet or worksheet. | [ExcelCharts.java](ExcelSpreadsheetApi/DocumentElements/ExcelCharts/src/main/java/com/devexpress/demos/ExcelCharts.java) |
| Excel Shapes | Adds a picture, text box, shape, or shape group to a worksheet. | [ExcelShapes.java](ExcelSpreadsheetApi/DocumentElements/ExcelShapes/src/main/java/com/devexpress/demos/ExcelShapes.java) |
| Excel Tables | Creates a table with a total row and applies a predefined or custom table style. | [ExcelTables.java](ExcelSpreadsheetApi/DocumentElements/ExcelTables/src/main/java/com/devexpress/demos/ExcelTables.java) |
| Excel Encrypt Password | Protects a workbook with password encryption. | [ExcelEncryptPassword.java](ExcelSpreadsheetApi/DocumentProtection/ExcelEncryptPassword/src/main/java/com/devexpress/demos/ExcelEncryptPassword.java) |
| Excel Inspect And Sanitize | Detects or removes hidden and sensitive content in a workbook. | [ExcelInspectAndSanitize.java](ExcelSpreadsheetApi/DocumentProtection/ExcelInspectAndSanitize/src/main/java/com/devexpress/demos/ExcelInspectAndSanitize.java) |
| Excel Protect Workbook | Protects workbook structure and windows with a password. | [ExcelProtectWorkbook.java](ExcelSpreadsheetApi/DocumentProtection/ExcelProtectWorkbook/src/main/java/com/devexpress/demos/ExcelProtectWorkbook.java) |
| Excel Protect Worksheet | Protects worksheets with a password and specifies which actions users can perform. | [ExcelProtectWorksheet.java](ExcelSpreadsheetApi/DocumentProtection/ExcelProtectWorksheet/src/main/java/com/devexpress/demos/ExcelProtectWorksheet.java) |
| Excel Secure Document Loading | Loads a workbook with size and structure limits and strips unsafe content such as macros and external links. | [ExcelSecureDocumentLoading.java](ExcelSpreadsheetApi/DocumentProtection/ExcelSecureDocumentLoading/src/main/java/com/devexpress/demos/ExcelSecureDocumentLoading.java) |
| Excel Cell Formatting | Applies font, fill, and alignment settings to cells directly or through a custom cell style. | [ExcelCellFormatting.java](ExcelSpreadsheetApi/Formatting/ExcelCellFormatting/src/main/java/com/devexpress/demos/ExcelCellFormatting.java) |
| Excel Rich Text Formatting | Applies different fonts and colors to parts of cell text. | [ExcelRichTextFormatting.java](ExcelSpreadsheetApi/Formatting/ExcelRichTextFormatting/src/main/java/com/devexpress/demos/ExcelRichTextFormatting.java) |
| Excel Clear Contents | Clears all content, values, formatting, hyperlinks, or comments from the used range of a worksheet. | [ExcelClearContents.java](ExcelSpreadsheetApi/ManageSheets/ExcelClearContents/src/main/java/com/devexpress/demos/ExcelClearContents.java) |
| Excel Filter Data | Applies an AutoFilter to worksheet data and filters a column by values. | [ExcelFilterData.java](ExcelSpreadsheetApi/ManageSheets/ExcelFilterData/src/main/java/com/devexpress/demos/ExcelFilterData.java) |
| Excel Format Rows Columns | Inserts, removes, resizes, or hides rows and columns in a worksheet. | [ExcelFormatRowsColumns.java](ExcelSpreadsheetApi/ManageSheets/ExcelFormatRowsColumns/src/main/java/com/devexpress/demos/ExcelFormatRowsColumns.java) |
| Excel Insert Cell Values | Inserts text, numeric, date, and image values into worksheet cells. | [ExcelInsertCellValues.java](ExcelSpreadsheetApi/ManageSheets/ExcelInsertCellValues/src/main/java/com/devexpress/demos/ExcelInsertCellValues.java) |
| Excel Sort Data | Sorts a cell range by column values in ascending or descending order. | [ExcelSortData.java](ExcelSpreadsheetApi/ManageSheets/ExcelSortData/src/main/java/com/devexpress/demos/ExcelSortData.java) |
| Excel Worksheet Operations | Adds a worksheet to a workbook. | [ExcelWorksheetOperations.java](ExcelSpreadsheetApi/ManageSheets/ExcelWorksheetOperations/src/main/java/com/devexpress/demos/ExcelWorksheetOperations.java) |
| Excel Merge Workbooks | Merges multiple workbooks into a single file. | [ExcelMergeWorkbooks.java](ExcelSpreadsheetApi/MergeSplitDocuments/ExcelMergeWorkbooks/src/main/java/com/devexpress/demos/ExcelMergeWorkbooks.java) |
| Excel Split Workbooks | Saves each visible worksheet in a workbook to a separate file. | [ExcelSplitWorkbooks.java](ExcelSpreadsheetApi/MergeSplitDocuments/ExcelSplitWorkbooks/src/main/java/com/devexpress/demos/ExcelSplitWorkbooks.java) |
| Excel Metadata | Reads document and custom properties of a workbook. | [ExcelMetadata.java](ExcelSpreadsheetApi/SearchExtract/ExcelMetadata/src/main/java/com/devexpress/demos/ExcelMetadata.java) |
| Excel Workbook Statistics | Collects statistics about worksheets, used cells, tables, charts, images, and shapes in a workbook. | [ExcelWorkbookStatistics.java](ExcelSpreadsheetApi/SearchExtract/ExcelWorkbookStatistics/src/main/java/com/devexpress/demos/ExcelWorkbookStatistics.java) |

### Barcode Generation API for Java

| Demo | Description | Project |
|------|-------------|--------|
| Barcode Aztec | Generates an Aztec barcode image. | [BarcodeAztec.java](BarcodeGenerationApi/BarcodeAztec/src/main/java/com/devexpress/demos/BarcodeAztec.java) |
| Barcode Codabar | Generates a Codabar barcode image. | [BarcodeCodabar.java](BarcodeGenerationApi/BarcodeCodabar/src/main/java/com/devexpress/demos/BarcodeCodabar.java) |
| Barcode Code 11 | Generates a Code 11 barcode image. | [BarcodeCode11.java](BarcodeGenerationApi/BarcodeCode11/src/main/java/com/devexpress/demos/BarcodeCode11.java) |
| Barcode Code 128 | Generates a Code 128 barcode image. | [BarcodeCode128.java](BarcodeGenerationApi/BarcodeCode128/src/main/java/com/devexpress/demos/BarcodeCode128.java) |
| Barcode Code 39 | Generates a Code 39 barcode image. | [BarcodeCode39.java](BarcodeGenerationApi/BarcodeCode39/src/main/java/com/devexpress/demos/BarcodeCode39.java) |
| Barcode Code 39 Extended | Generates an extended Code 39 barcode image. | [BarcodeCode39Extended.java](BarcodeGenerationApi/BarcodeCode39Extended/src/main/java/com/devexpress/demos/BarcodeCode39Extended.java) |
| Barcode Code 93 | Generates a Code 93 barcode image. | [BarcodeCode93.java](BarcodeGenerationApi/BarcodeCode93/src/main/java/com/devexpress/demos/BarcodeCode93.java) |
| Barcode Code 93 Extended | Generates an extended Code 93 barcode image. | [BarcodeCode93Extended.java](BarcodeGenerationApi/BarcodeCode93Extended/src/main/java/com/devexpress/demos/BarcodeCode93Extended.java) |
| Barcode Data Matrix | Generates a Data Matrix barcode image. | [BarcodeDataMatrix.java](BarcodeGenerationApi/BarcodeDataMatrix/src/main/java/com/devexpress/demos/BarcodeDataMatrix.java) |
| Barcode Data Matrix GS1 | Generates a GS1 Data Matrix barcode image. | [BarcodeDataMatrixGs1.java](BarcodeGenerationApi/BarcodeDataMatrixGs1/src/main/java/com/devexpress/demos/BarcodeDataMatrixGs1.java) |
| Barcode Deutsche Post Identcode | Generates a Deutsche Post Identcode barcode image. | [BarcodeDeutschePostIdentcode.java](BarcodeGenerationApi/BarcodeDeutschePostIdentcode/src/main/java/com/devexpress/demos/BarcodeDeutschePostIdentcode.java) |
| Barcode Deutsche Post Leitcode | Generates a Deutsche Post Leitcode barcode image. | [BarcodeDeutschePostLeitcode.java](BarcodeGenerationApi/BarcodeDeutschePostLeitcode/src/main/java/com/devexpress/demos/BarcodeDeutschePostLeitcode.java) |
| Barcode EAN-13 | Generates an EAN-13 barcode image. | [BarcodeEan13.java](BarcodeGenerationApi/BarcodeEan13/src/main/java/com/devexpress/demos/BarcodeEan13.java) |
| Barcode EAN-8 | Generates an EAN-8 barcode image. | [BarcodeEan8.java](BarcodeGenerationApi/BarcodeEan8/src/main/java/com/devexpress/demos/BarcodeEan8.java) |
| Barcode GS1-128 | Generates a GS1-128 barcode image. | [BarcodeGs1128.java](BarcodeGenerationApi/BarcodeGs1128/src/main/java/com/devexpress/demos/BarcodeGs1128.java) |
| Barcode GS1 DataBar | Generates a GS1 DataBar barcode image. | [BarcodeGs1DataBar.java](BarcodeGenerationApi/BarcodeGs1DataBar/src/main/java/com/devexpress/demos/BarcodeGs1DataBar.java) |
| Barcode Industrial 2 of 5 | Generates an Industrial 2 of 5 barcode image. | [BarcodeIndustrial2of5.java](BarcodeGenerationApi/BarcodeIndustrial2of5/src/main/java/com/devexpress/demos/BarcodeIndustrial2of5.java) |
| Barcode Intelligent Mail | Generates an Intelligent Mail barcode image. | [BarcodeIntelligentMail.java](BarcodeGenerationApi/BarcodeIntelligentMail/src/main/java/com/devexpress/demos/BarcodeIntelligentMail.java) |
| Barcode Intelligent Mail Package | Generates an Intelligent Mail Package barcode image. | [BarcodeIntelligentMailPackage.java](BarcodeGenerationApi/BarcodeIntelligentMailPackage/src/main/java/com/devexpress/demos/BarcodeIntelligentMailPackage.java) |
| Barcode Interleaved 2 of 5 | Generates an Interleaved 2 of 5 barcode image. | [BarcodeInterleaved2of5.java](BarcodeGenerationApi/BarcodeInterleaved2of5/src/main/java/com/devexpress/demos/BarcodeInterleaved2of5.java) |
| Barcode ITF-14 | Generates an ITF-14 barcode image. | [BarcodeItf14.java](BarcodeGenerationApi/BarcodeItf14/src/main/java/com/devexpress/demos/BarcodeItf14.java) |
| Barcode Matrix 2 of 5 | Generates a Matrix 2 of 5 barcode image. | [BarcodeMatrix2of5.java](BarcodeGenerationApi/BarcodeMatrix2of5/src/main/java/com/devexpress/demos/BarcodeMatrix2of5.java) |
| Barcode Micro QR Code | Generates a Micro QR Code barcode image. | [BarcodeMicroQrCode.java](BarcodeGenerationApi/BarcodeMicroQrCode/src/main/java/com/devexpress/demos/BarcodeMicroQrCode.java) |
| Barcode MSI Plessey | Generates an MSI Plessey barcode image. | [BarcodeMsiPlessey.java](BarcodeGenerationApi/BarcodeMsiPlessey/src/main/java/com/devexpress/demos/BarcodeMsiPlessey.java) |
| Barcode PDF417 | Generates a PDF417 barcode image. | [BarcodePdf417.java](BarcodeGenerationApi/BarcodePdf417/src/main/java/com/devexpress/demos/BarcodePdf417.java) |
| Barcode Pharmacode | Generates a Pharmacode barcode image. | [BarcodePharmacode.java](BarcodeGenerationApi/BarcodePharmacode/src/main/java/com/devexpress/demos/BarcodePharmacode.java) |
| Barcode PostNet | Generates a PostNet barcode image. | [BarcodePostNet.java](BarcodeGenerationApi/BarcodePostNet/src/main/java/com/devexpress/demos/BarcodePostNet.java) |
| Barcode QR Code | Generates a QR Code barcode image. | [BarcodeQrCode.java](BarcodeGenerationApi/BarcodeQrCode/src/main/java/com/devexpress/demos/BarcodeQrCode.java) |
| Barcode QR Code GS1 | Generates a GS1 QR Code barcode image. | [BarcodeQrCodeGs1.java](BarcodeGenerationApi/BarcodeQrCodeGs1/src/main/java/com/devexpress/demos/BarcodeQrCodeGs1.java) |
| Barcode SSCC-18 | Generates an SSCC-18 barcode image. | [BarcodeSscc18.java](BarcodeGenerationApi/BarcodeSscc18/src/main/java/com/devexpress/demos/BarcodeSscc18.java) |
| Barcode UPC-A | Generates a UPC-A barcode image. | [BarcodeUpca.java](BarcodeGenerationApi/BarcodeUpca/src/main/java/com/devexpress/demos/BarcodeUpca.java) |
| Barcode UPC-E0 | Generates a UPC-E0 barcode image. | [BarcodeUpce0.java](BarcodeGenerationApi/BarcodeUpce0/src/main/java/com/devexpress/demos/BarcodeUpce0.java) |
| Barcode UPC-E1 | Generates a UPC-E1 barcode image. | [BarcodeUpce1.java](BarcodeGenerationApi/BarcodeUpce1/src/main/java/com/devexpress/demos/BarcodeUpce1.java) |
| Barcode UPC Supplemental 2 | Generates a UPC supplemental 2-digit barcode image. | [BarcodeUpcSupplemental2.java](BarcodeGenerationApi/BarcodeUpcSupplemental2/src/main/java/com/devexpress/demos/BarcodeUpcSupplemental2.java) |
| Barcode UPC Supplemental 5 | Generates a UPC supplemental 5-digit barcode image. | [BarcodeUpcSupplemental5.java](BarcodeGenerationApi/BarcodeUpcSupplemental5/src/main/java/com/devexpress/demos/BarcodeUpcSupplemental5.java) |


### OCR API for Java

| Demo | Description | Project |
|------|-------------|--------|
| OCR Recognize Images | Recognizes text in a scanned image and creates a searchable PDF document. | [OcrRecognizeImages.java](OcrApi/OcrRecognizeImages/src/main/java/com/devexpress/demos/OcrRecognizeImages.java) |
| OCR Recognize PDF | Recognizes text on scanned PDF pages and creates a searchable PDF document. | [OcrRecognizePdf.java](OcrApi/OcrRecognizePdf/src/main/java/com/devexpress/demos/OcrRecognizePdf.java) |
| OCR Recognize Region | Recognizes text in a predefined region (header, body, or footer) of scanned PDF pages. | [OcrRecognizeRegion.java](OcrApi/OcrRecognizeRegion/src/main/java/com/devexpress/demos/OcrRecognizeRegion.java) |

## Prerequisites

- Java Development Kit (JDK) 17 or later
- Gradle 8.14 or later
- IntelliJ IDEA, Eclipse, or Visual Studio Code with Java extensions

## Documentation

- [Office & PDF File API for Java Documentation](https://docs.devexpress.com/OfficeFileApiJava/405691/office-file-api) 
- [PDF Document API for Java](https://docs.devexpress.com/OfficeFileApiJava/405992/pdf-document-api/pdf-document-api)
- [Spreadsheet Document API for Java](https://docs.devexpress.com/OfficeFileApiJava/406308/spreadsheet-document-api/spreadsheet-document-api)
- [Presentation API for Java](https://docs.devexpress.com/OfficeFileApiJava/405860/presentation-api/presentation-api-overview)
- [Barcode Generation API for Java](https://docs.devexpress.com/OfficeFileApiJava/405819/barcode-generation-api/barcode-generation-api)
