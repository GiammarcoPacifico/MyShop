package Business.Bridge;

import Business.CartEntry;
import Business.ShoppingCart;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.awt.*;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PdfBoxAPI implements PdfAPI {
    public void generatePdf(String outfile) {
        try (PDDocument document = new PDDocument())
        {
            ShoppingCart cart = ShoppingCart.getInstance();

            PDDocumentInformation pdd = document.getDocumentInformation();
            pdd.setAuthor("MyShop");
            pdd.setTitle("Order");
            PDPage firstPage = new PDPage(PDRectangle.A4);
            document.addPage(firstPage);

            Format d_format = new SimpleDateFormat("dd/MM/yyyy");
            Format t_format = new SimpleDateFormat("HH:mm");

            int pageWidth = (int) PDRectangle.A4.getWidth();
            int pageHeight = (int) PDRectangle.A4.getHeight();

            PDPageContentStream contentStream = new PDPageContentStream(document, firstPage);

            PDFont font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
            PDFont italicFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE);

            PdfText pdfText = new PdfText(document, contentStream);

            pdfText.addSingleLineText("Customer Name: " + cart.getCustomer().getUsername(), 25, pageHeight - 250, font, 16, Color.BLACK);
            pdfText.addSingleLineText("Cell Number: " + cart.getCustomer().getTelephone(), 25, pageHeight - 274, font, 16, Color.BLACK);
            pdfText.addSingleLineText("Point of Sale: " + cart.getPointOfSale().getName(), 25, pageHeight - 298, font, 16, Color.BLACK);

            PDImageXObject headImage = PDImageXObject.createFromFile(".idea/resources/myshop_icon.png", document);
            contentStream.drawImage(headImage, 25, pageHeight - 220, 200, 200);

            String invoiceNumber = "Invoice#";
            float textWidth = pdfText.getTextWidth(invoiceNumber, font, 16);
            pdfText.addSingleLineText(invoiceNumber, (int) (pageWidth - 25 - textWidth), pageHeight - 40, font, 16, Color.BLACK);

            float dateTextWidth = pdfText.getTextWidth("Date:" + d_format.format(cart.getDate()), font, 16);
            pdfText.addSingleLineText("Date: " + d_format.format(cart.getDate()), (int) (pageWidth - 25 - dateTextWidth),
                    pageHeight - 64, font, 16, Color.BLACK); //+14 di altezza

            String time = t_format.format(new Date());
            float timeTextWidth = pdfText.getTextWidth("Time: " + time, font, 16);
            pdfText.addSingleLineText("Time: " + time, (int) (pageWidth - 25 - dateTextWidth),
                    pageHeight - 88, font, 16, Color.BLACK); //+14 di altezza

            PdfTable myTable = new PdfTable(document, contentStream);
            int[] cellWidths = {160, 100, 90, 100};
            myTable.setTable(cellWidths, 30, 25, pageHeight - 350);
            myTable.setTableFont(font, 16, Color.BLACK);

            Color tableHeadColor = new Color(0, 168, 243);
            Color tableBodyColor = new Color(220, 220, 220);
            Color tableTotalColor = new Color(0, 210, 240);

            DecimalFormat df = new DecimalFormat();
            df.setMaximumFractionDigits(2);

            myTable.addCell("Items", tableHeadColor);
            myTable.addCell("Price (€)", tableHeadColor);
            myTable.addCell("Quantity", tableHeadColor);
            myTable.addCell("Total (€)", tableHeadColor);

            for (CartEntry entry : cart.getEntries()) {
                myTable.addCell(entry.getArticle().getName(), tableBodyColor);
                myTable.addCell(String.valueOf(df.format(entry.getArticle().getPrice())), tableBodyColor);
                myTable.addCell(String.valueOf(entry.getQuantity()), tableBodyColor);
                myTable.addCell(String.valueOf(df.format((entry.getArticle().getPrice() * entry.getQuantity()))), tableBodyColor);
            }

            myTable.addCell("", null);
            myTable.addCell("", null);
            myTable.addCell("Total (€):", tableHeadColor);
            myTable.addCell(String.valueOf(df.format(cart.getTotalPrice())), tableTotalColor);

            contentStream.close();
            document.save(outfile);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
