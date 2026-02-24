package Business.Bridge;

public class DocumentOrder extends Document {

    public DocumentOrder(PdfAPI pdfAPI) {
        super(pdfAPI);
    }

    @Override
    public void makePdf() {
        String filename = ".idea/pdfoutput/order.pdf";
        pdfAPI.generatePdf(filename);
    }
}
