package com.devexpress.demos;

import com.devexpress.docs.OfficeImage;
import com.devexpress.docs.office.LineStyle;
import com.devexpress.docs.office.ShapeType;
import com.devexpress.docs.office.SolidFill;
import com.devexpress.docs.office.TextArea;
import com.devexpress.docs.spreadsheet.*;
import com.devexpress.drawing.DXImage;
import com.devexpress.system.drawing.Color;

import java.io.*;

public class ExcelShapes {

    enum ShapeActionType {
        PICTURE,
        TEXTBOX,
        FIGURE,
        GROUP
    }

    static final String IMAGE_FILE_PATH = "SharedFiles/Photo1.jpeg";
    static final String OUTPUT_DIRECTORY_NAME = "Output";
    static final String OUTPUT_DIRECTORY_DEMO_NAME = ExcelShapes.class.getSimpleName();
    static final String OUTPUT_FILE_NAME = "Shape_Document.xlsx";
    static final ShapeActionType SHAPE_ACTION = ShapeActionType.PICTURE;
    static final boolean EMBEDDED = true;
    static final String SHAPE_TEXT = "Sample Text";
    static final float SHAPE_WIDTH = 450;
    static final float SHAPE_HEIGHT = 450;
    static final float OUTLINE_WIDTH = 4;
    static final int NUMBER_OF_SHAPES = 3;
    static final ShapeType SHAPE_GEOMETRY = ShapeType.getRectangle();
    static final Color OUTLINE_COLOR = parseColor("#9E67FF");
    static final Color FILL_COLOR = parseColor("#FFFFFF");
    static final DocumentFormat OUTPUT_FORMAT = DocumentFormat.XLSX;

    public static void main(String[] args) {
        try {
            ByteArrayOutputStream outputStream;
            try (InputStream imageStream = ExcelShapes.class.getResourceAsStream("/" + IMAGE_FILE_PATH)) {
                if (imageStream == null)
                    throw new FileNotFoundException("Resource not found: " + IMAGE_FILE_PATH);
                switch (SHAPE_ACTION) {
                    case TEXTBOX:
                        outputStream = generateWorkbookWithTextbox(SHAPE_TEXT, SHAPE_WIDTH, SHAPE_HEIGHT, FILL_COLOR, OUTLINE_COLOR, OUTLINE_WIDTH, OUTPUT_FORMAT);
                        break;
                    case FIGURE:
                        outputStream = generateWorkbookWithFigure(SHAPE_GEOMETRY, SHAPE_WIDTH, SHAPE_HEIGHT, FILL_COLOR, OUTLINE_COLOR, OUTLINE_WIDTH, OUTPUT_FORMAT);
                        break;
                    case GROUP:
                        outputStream = generateWorkbookWithShapeGroup(SHAPE_GEOMETRY, NUMBER_OF_SHAPES, SHAPE_WIDTH, SHAPE_HEIGHT, FILL_COLOR, OUTLINE_COLOR, OUTLINE_WIDTH, OUTPUT_FORMAT);
                        break;
                    case PICTURE:
                    default:
                        outputStream = generateWorkbookWithImage(imageStream, EMBEDDED, OUTLINE_COLOR, OUTLINE_WIDTH, OUTPUT_FORMAT);
                        break;
                }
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

    static ByteArrayOutputStream generateWorkbookWithImage(InputStream imageStream, boolean embedded, Color outlineColor,
            float outlineWidth, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Images");

            if (embedded) {
                CellImage cellImage = new CellImage(new OfficeImage(DXImage.fromStream(imageStream)), "Sample Image", true);
                worksheet.getCells().get("B2").setImage(cellImage);
            } else {
                PictureShape imageShape = new PictureShape(DXImage.fromStream(imageStream), ShapeAnchorType.TWO_CELLS);
                imageShape.setShapeAnchor(new TwoCellAnchor(1, 1, 11, 4));
                imageShape.setAlternativeText("Sample Image");

                imageShape.setOutline(createOutline(outlineColor, outlineWidth));

                worksheet.getShapes().add(imageShape);
            }

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream generateWorkbookWithTextbox(String text, float width, float height,
            Color fillColor, Color outlineColor, float outlineWidth, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("TextBox");

            Shape textBox = new Shape(ShapeAnchorType.TOP_LEFT_CELL);
            textBox.setShapeAnchor(createCellAnchor(1, 1, width, height));
            textBox.setTextArea(new TextArea(text));
            formatShape(textBox, outlineWidth, outlineColor, fillColor);

            worksheet.getShapes().add(textBox);

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream generateWorkbookWithFigure(ShapeType geometry, float width, float height,
            Color fillColor, Color outlineColor, float outlineWidth, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Figure");

            Shape figure = worksheet.getShapes().addShape(geometry, ShapeAnchorType.TOP_LEFT_CELL);
            figure.setShapeAnchor(createCellAnchor(1, 1, width, height));
            formatShape(figure, outlineWidth, outlineColor, fillColor);

            return createOutputStream(workbook, outputFormat);
        }
    }

    static ByteArrayOutputStream generateWorkbookWithShapeGroup(ShapeType geometry, int numberOfShapes, float width, float height,
            Color fillColor, Color outlineColor, float outlineWidth, DocumentFormat outputFormat) {
        try (Workbook workbook = new Workbook()) {
            Worksheet worksheet = workbook.getWorksheets().get(0);
            worksheet.setName("Shape Group");

            ShapeBase[] shapes = new ShapeBase[numberOfShapes];
            for (int i = 0; i < numberOfShapes; i++) {
                AbsoluteAnchor anchor = new AbsoluteAnchor();
                anchor.setX(i * 150);
                anchor.setY(i * 150);
                anchor.setWidth(width);
                anchor.setHeight(height);

                Shape shape = new Shape(ShapeAnchorType.ABSOLUTE);
                shape.setType(geometry);
                shape.setShapeAnchor(anchor);
                formatShape(shape, outlineWidth, outlineColor, fillColor);
                shapes[i] = shape;
            }

            worksheet.getShapes().addShapeGroup(ShapeAnchorType.ABSOLUTE, shapes);

            return createOutputStream(workbook, outputFormat);
        }
    }

    static CellAnchor createCellAnchor(int topLeftRowIndex, int topLeftColumnIndex, float width, float height) {
        CellAnchor anchor = new CellAnchor();
        anchor.setTopLeftRowIndex(topLeftRowIndex);
        anchor.setTopLeftColumnIndex(topLeftColumnIndex);
        anchor.setWidth(width);
        anchor.setHeight(height);
        return anchor;
    }

    static void formatShape(Shape shape, float outlineWidth, Color outlineColor, Color fillColor) {
        shape.setFill(new SolidFill(fillColor));
        shape.setOutline(createOutline(outlineColor, outlineWidth));
    }

    static LineStyle createOutline(Color color, float width) {
        LineStyle outline = new LineStyle();
        outline.setFill(new SolidFill(color));
        outline.setWidth(width);
        return outline;
    }

    static ByteArrayOutputStream createOutputStream(Workbook workbook, DocumentFormat outputFormat) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.save(outputStream, outputFormat);
        return outputStream;
    }

    static Color parseColor(String hex) {
        int r = Integer.parseInt(hex.substring(1, 3), 16);
        int g = Integer.parseInt(hex.substring(3, 5), 16);
        int b = Integer.parseInt(hex.substring(5, 7), 16);
        return Color.fromArgb(255, r, g, b);
    }
}
