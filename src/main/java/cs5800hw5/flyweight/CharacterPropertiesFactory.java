package cs5800hw5.flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CharacterPropertiesFactory {
    private static final Map<Integer, CharacterProperties> characterPropertiesMap = new HashMap<>();

    public static CharacterProperties getCharacterProperties(String font, String color, int size) {
        int characterPropertiesHash = getHashCode(font, color, size);
        if (!characterPropertiesMap.containsKey(characterPropertiesHash)) {
            characterPropertiesMap.put(characterPropertiesHash, new CharacterProperties(font, color, size));
        }
        return characterPropertiesMap.get(characterPropertiesHash);
    }

    private static int getHashCode(String font, String color, int size) {
        return Objects.hash(font, color, size);
    }
}
