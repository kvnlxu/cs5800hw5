package cs5800hw5.flyweight;

import org.junit.Test;

import static org.junit.Assert.*;

public class CharacterPropertiesFactoryTest {
    @Test
    public void testSamePropertiesAreEqual() {
        assertNotNull(CharacterPropertiesFactory.getCharacterProperties("Arial", "Red", 12));
        assertEquals(CharacterPropertiesFactory.getCharacterProperties("Arial", "Red", 12), CharacterPropertiesFactory.getCharacterProperties("Arial", "Red", 12));
        assertNotEquals(CharacterPropertiesFactory.getCharacterProperties("Arial", "Red", 12), CharacterPropertiesFactory.getCharacterProperties("Arial", "Red", 14));
    }
}
