package cs5800hw5.flyweight;

import java.util.Objects;

public class CharacterProperties {
    private final String font;
    private final String color;
    private final int size;

    public CharacterProperties(String font, String Color, int size) {
        this.font = font;
        this.color = Color;
        this.size = size;
    }

    public String getFont() {
        return font;
    }

    public String getColor() {
        return color;
    }

    public int getSize() {
        return size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CharacterProperties that = (CharacterProperties) o;
        return Objects.equals(font, that.font) &&
                Objects.equals(color, that.color) &&
                size == that.size;
    }
}
