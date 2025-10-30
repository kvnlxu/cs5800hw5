package cs5800hw5.flyweight;

public class TextEditor {
    private Document document;
    private String documentName;

    public TextEditor() {
        this.document = new Document();
    }

    public void createDocument(String documentName) {
        System.out.println("Creating document: " + documentName);
        this.documentName = documentName;
    }

    public void openDocument(String documentName) {
        System.out.println("Opening document: " + documentName);
        this.documentName = documentName;
    }

    public void saveDocument() {
        System.out.println("Saving document: " + this.documentName);
    }

    public Document getDocument() {
        return document;
    }

    public String getDocumentName() {
        return documentName;
    }
}
