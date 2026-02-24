package Business.Bridge;

public abstract class Document {

    protected  PdfAPI pdfAPI;

    public Document(PdfAPI pdfAPI) {
        this.pdfAPI = pdfAPI;
    }

    public abstract void makePdf();

}
