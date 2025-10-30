package cs5800hw5.flyweight;

public class Driver {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.createDocument("myDoc");
        Document document = editor.getDocument();
        document.addString("Hello", "Arial", "Red", 12);
        document.addString("World", "Calibri", "Blue", 14);
        document.addString("CS", "Verdana", "Black", 16);
        document.addString("58", "Verdana", "Blue", 16);
        document.addString("00", "Verdana", "Black", 16);
        System.out.println(document);
        editor.saveDocument();
    }
}
