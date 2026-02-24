package Business.Bridge;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;

import java.awt.*;
import java.io.IOException;

public class PdfTable {
    PDDocument document;
    PDPageContentStream contentStream;
    private int[] colWidths;
    private int cellHeights;
    private int xPosition;
    private int yPosition;
    private int colPosition = 0;
    private int xInitialPosition;
    private float fontSize;
    private PDFont font;
    private Color fontColor;

    public PdfTable(PDDocument document, PDPageContentStream contentStream) {
        this.document = document;
        this.contentStream = contentStream;
    }

    void setTable(int[] colWidths, int cellHeights, int xPosition, int yPosition) {
        this.colWidths = colWidths;
        this.cellHeights = cellHeights;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        xInitialPosition = xPosition;
    }

    void setTableFont(PDFont font, float fontSize, Color fontColor) {
        this.font = font;
        this.fontSize = fontSize;
        this.fontColor = fontColor;
    }

    void addCell(String text, Color fillColor) throws IOException {
        contentStream.setStrokingColor(1f);
        if (fillColor != null) {
            contentStream.setNonStrokingColor(fillColor);
        }

        contentStream.addRect(xPosition, yPosition, colWidths[colPosition], cellHeights);

        if (fillColor == null) {
            contentStream.stroke();
        } else {
            contentStream.fillAndStroke();
        }
        contentStream.beginText();
        contentStream.setNonStrokingColor(fontColor);

        if (colPosition == 1 || colPosition == 3) {
            float fontWidth = font.getStringWidth(text) / 1000 * fontSize;
            contentStream.newLineAtOffset(xPosition + colWidths[colPosition] - 20 - fontWidth, yPosition + 10);
        } else if (colPosition == 2) {
            float fontWidth = font.getStringWidth(text) / 1000 * fontSize;
            contentStream.newLineAtOffset(xPosition + colWidths[colPosition] - 15 - fontWidth, yPosition + 10);
        } else {
            contentStream.newLineAtOffset(xPosition + 20, yPosition + 10);
        }

        contentStream.showText(text);
        contentStream.endText();

        xPosition = xPosition + colWidths[colPosition];
        colPosition++;

        if (colPosition == colWidths.length) {
            colPosition = 0;
            xPosition = xInitialPosition;
            yPosition -= cellHeights;
        }
    }
}

