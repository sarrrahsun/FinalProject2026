import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testValidDepartmentNameTwoWords() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    void testValidDepartmentNameOneWord() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Mathematics"));
    }

    @Test
    void testValidDepartmentNameLowerCase() {
        Assertions.assertTrue(Department.isDepartmentNameValid("pure and applied sciences"));
    }

    @Test
    void testValidDepartmentNameMultipleWords() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science And Math"));
    }

    @Test
    void testValidDepartmentNameWithNumbers() {
        Assertions.assertFalse(Department.isDepartmentNameValid("Music123"));
    }

    @Test
    void testValidDepartmentNameSpecialCharacters() {
        Assertions.assertFalse(Department.isDepartmentNameValid("Architectural-Technology"));
    }

    @Test
    void testValidDepartmentNameJustNumbers() {
        Assertions.assertFalse(Department.isDepartmentNameValid("12345"));
    }

    @Test
    void testValidDepartmentNameEmpty() {
        Assertions.assertFalse(Department.isDepartmentNameValid(""));
    }

    @Test
    void testValidDepartmentNameNull() {
        Assertions.assertFalse(Department.isDepartmentNameValid(null));
    }
}