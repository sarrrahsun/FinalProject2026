import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class UtilTest {
    @Test
    void testTitleCaseLowerCase() {
        String expected = "Computer Science";
        String result = Util.toTitleCase("computer science");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseUpperCase() {
        String expected = "Computer Science";
        String result = Util.toTitleCase("COMPUTER SCIENCE");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseMixedCase() {
        String expected = "Computer Science";
        String result = Util.toTitleCase("cOmpuTer SciEncE");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseOneWord() {
        String expected = "Mathematics";
        String result = Util.toTitleCase("mathematics");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseOneLetter() {
        String expected = "X";
        String result = Util.toTitleCase("x");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseMultipleLetters() {
        String expected = "X Y Z";
        String result = Util.toTitleCase("x y z");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseWithNumbers() {
        String expected = "Math 1";
        String result = Util.toTitleCase("math 1");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseEmpty() {
        String expected = "";
        String result = Util.toTitleCase("");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testTitleCaseWithSpaces() {
        String expected = "Math";
        String result = Util.toTitleCase(" math ");

        Assertions.assertEquals(expected, result);
    }
}