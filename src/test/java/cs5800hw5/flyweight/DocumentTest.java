package cs5800hw5.flyweight;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DocumentTest {
    @Test
    public void testDocumentAddCharacters(){
        String font = "Arial";
        String color = "Black";
        int size = 12;
        Document document = new Document();

        assertEquals(0, document.getFileContent().size());
        document.addCharacter('C', font, color, size);
        assertEquals(1, document.getFileContent().size());
        document.addCharacter('S', font, color, size);
        assertEquals(2, document.getFileContent().size());

    }

    @Test
    public void testDocumentAddString(){
        String font = "Arial";
        String color = "Black";
        int size = 12;
        Document document = new Document();

        assertEquals(0, document.getFileContent().size());
        document.addString("Hello", font, color, size);
        assertEquals(5, document.getFileContent().size());
        document.addString("CS5800", font, color, size);
        assertEquals(11, document.getFileContent().size());
    }

    @Test
    public void testDocumentRemoveCharacters(){
        String font = "Arial";
        String color = "Black";
        int size = 12;
        Document document = new Document();

        document.addString("Hello", font, color, size);
        document.deleteCharacters(3);
        assertEquals(2, document.getFileContent().size());
        document.deleteCharacters(2);
        assertEquals(0, document.getFileContent().size());
        document.deleteCharacters(50);
        assertEquals(0, document.getFileContent().size());
    }

}
