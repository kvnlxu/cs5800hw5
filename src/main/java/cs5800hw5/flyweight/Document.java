package cs5800hw5.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Document {
    private final List<Character> fileContent = new ArrayList<>();

    public void addCharacter(char c, String font, String color, int size) {
        CharacterProperties properties = CharacterPropertiesFactory.getCharacterProperties(font, color, size);
        Character character = new Character(c, properties);
        fileContent.add(character);
    }

    public void addString(String string, String font, String color, int size) {
        for (char c : string.toCharArray()) {
            addCharacter(c, font, color, size);
        }
    }

    public void deleteCharacters(int count) {
        for (int i = 0; i < count; i++) {
            if(!fileContent.isEmpty()) {
                fileContent.removeLast();
            }
        }
    }

    public List<Character> getFileContent() {
        return fileContent;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Character character : fileContent) {
            sb.append(character.toString()).append("\n");
        }
        return sb.toString();
    }
}
