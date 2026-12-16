import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    // TEST FOR ValidPostalCode METHOD
    @Test
    void testValidPostalCode() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    void testValidPostalCodeLowercase() {
        Assertions.assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }

    @Test
    void testValidPostalCodeShort() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2"));
    }

    @Test
    void testValidPostalCodeLong() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C3D4"));
    }

    @Test
    void testValidPostalCodeAllLetters() {
        Assertions.assertFalse(Address.isPostalCodeValid("ABCDEF"));
    }

    @Test
    void testValidPostalCodeAllNumbers() {
        Assertions.assertFalse(Address.isPostalCodeValid("123456"));
    }

    @Test
    void testValidPostalCodeIncorrectPattern() {
        Assertions.assertFalse(Address.isPostalCodeValid("1A2B3C"));
    }

    @Test
    void testValidPostalCodeSpecialCharacter() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B?C3"));
    }

    @Test
    void testValidPostalCodeSpace() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B 2C3"));
    }

    @Test
    void testValidPostalCodeEmpty() {
        Assertions.assertFalse(Address.isPostalCodeValid(""));
    }

    @Test
    void testValidPostalCodeNull() {
        Assertions.assertFalse(Address.isPostalCodeValid(null));
    }
}