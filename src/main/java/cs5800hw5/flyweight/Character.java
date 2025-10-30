package cs5800hw5.flyweight;

public class Character {
    private char character;
    private CharacterProperties properties;

    public Character(char character, CharacterProperties properties) {
        this.character = character;
        this.properties = properties;
    }

    public char getCharacter() {
        return character;
    }

    public void setCharacter(char character) {
        this.character = character;
    }

    public CharacterProperties getProperties() {
        return properties;
    }

    public void setProperties(CharacterProperties properties) {
        this.properties = properties;
    }

    public String toString() {
        return String.format("%c : {font: %s, color: %s, size: %d} Properties Identity Hashcode: %s", character, properties.getFont(), properties.getColor(), properties.getSize(), System.identityHashCode(properties));
    }
}
