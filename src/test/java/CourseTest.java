import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    // TEST ASSIGNMENT WEIGHT VALIDITY
    @Test
    void testValidAssignmentWeight() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 20);
        course.addAssignment("Midterm", 30);
        course.addAssignment("Final", 50);

        Assertions.assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void testAssignmentWeightBelow100() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 20);
        course.addAssignment("Exam", 50);

        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testAssignmentWeightAbove100() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 60);
        course.addAssignment("Exam", 60);

        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testEmptyAssignmentWeight() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testDecimalAssignmentWeight() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 12.5);
        course.addAssignment("Midterm", 37.5);
        course.addAssignment("Exam", 50);

        Assertions.assertTrue(course.isAssignmentWeightValid());
    }

    // TEST REGISTER STUDENT
    @Test
    void testRegisterStudent() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        boolean result = course.registerStudent(student);

        Assertions.assertTrue(result);
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
    }

    @Test
    void testRegisterDuplicateStudent() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Exam", 100);
        course.registerStudent(student);
        boolean result = course.registerStudent(student);

        Assertions.assertFalse(result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
    }

    @Test
    void testRegisterMultipleStudents() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student1 = new Student("John Smith", Student.Gender.MALE, address, department);
        Student student2 = new Student("Jane Doe", Student.Gender.FEMALE, address, department);

        course.registerStudent(student1);
        course.registerStudent(student2);

        Assertions.assertEquals(2, course.getRegisteredStudents().size());
        Assertions.assertTrue(course.getRegisteredStudents().contains(student1));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student2));
        Assertions.assertEquals(2, course.getFinalScores().size());
    }

    @Test
    void testRegisterStudentWithAssignments() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student);

        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getAssignments().get(1).getScores().get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    // TEST CALCULATE STUDENT'S AVERAGE
    @Test
    void testStudentsAverage() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student1 = new Student("John Smith", Student.Gender.MALE, address, department);
        Student student2 = new Student("Jane Doe", Student.Gender.FEMALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(0).getScores().set(1, 90);

        course.getAssignments().get(1).getScores().set(0, 70);
        course.getAssignments().get(1).getScores().set(1, 100);

        int[] expected = {74, 96};
        int[] actual = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testStudentsAverageSingleAssignment() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Exam", 100);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 95);

        int[] expected = {95};
        int[] actual = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testStudentsAverageRounding() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 50);
        course.addAssignment("Exam", 50);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 81);

        int[] expected = {81};
        int[] actual = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testStudentsAverageNullScores() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 50);
        course.addAssignment("Exam", 50);

        course.registerStudent(student);

        int[] expected = {0};
        int[] actual = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    void testStudentsAverageNoStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Exam", 100);

        int[] expected = {};
        int[] actual = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, actual);
    }

    // TEST ADD ASSIGNMENT
    @Test
    void testAddAssignment() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        boolean result = course.addAssignment("Quiz", 20);

        Assertions.assertTrue(result);
        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("Quiz", course.getAssignments().get(0).getAssignmentName());
        Assertions.assertEquals(20.0, course.getAssignments().get(0).getWeight(), 0.001);
    }

    @Test
    void testAddMultipleAssignments() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 20);
        course.addAssignment("Midterm", 30);
        course.addAssignment("Exam", 50);

        Assertions.assertEquals(3, course.getAssignments().size());
        Assertions.assertEquals("Quiz", course.getAssignments().get(0).getAssignmentName());
        Assertions.assertEquals("Midterm", course.getAssignments().get(1).getAssignmentName());
        Assertions.assertEquals("Exam", course.getAssignments().get(2).getAssignmentName());
    }

    @Test
    void testAddAssignmentWithStudents() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student1 = new Student("John Smith", Student.Gender.MALE, address, department);
        Student student2 = new Student("Jane Doe", Student.Gender.FEMALE, address, department);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.addAssignment("Exam", 100);

        Assertions.assertEquals(2, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(1));
    }

    @Test
    void testAddAssignmentWithoutStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Exam", 100);

        Assertions.assertTrue(course.getAssignments().get(0).getScores().isEmpty());
    }

    // TEST GENERATE SCORES
    @Test
    void testGenerateScores() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student1 = new Student("John Smith", Student.Gender.MALE, address, department);
        Student student2 = new Student("Jane Doe", Student.Gender.FEMALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.generateScores();

        for (Assignment assignment : course.getAssignments()) {
            Assertions.assertEquals(2, assignment.getScores().size());

            for (Integer score : assignment.getScores()) {
                Assertions.assertNotNull(score);
                Assertions.assertTrue(score >= 0 && score <= 100);
            }
        }

        Assertions.assertEquals(2, course.getFinalScores().size());

        for (Integer score : course.getFinalScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void testGenerateCorrectFinalScore() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student);
        course.generateScores();

        int quiz = course.getAssignments().get(0).getScores().get(0);
        int exam = course.getAssignments().get(1).getScores().get(0);

        int expected = (int) Math.round(quiz * 0.4 + exam * 0.6);
        int actual = course.getFinalScores().get(0);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void testGenerateScoresTwice() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Exam", 100);
        course.registerStudent(student);

        course.generateScores();
        course.generateScores();

        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNotNull(course.getFinalScores().get(0));
    }

    @Test
    void testGenerateScoresNoStudents() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Exam", 100);
        course.generateScores();

        Assertions.assertTrue(course.getFinalScores().isEmpty());
        Assertions.assertTrue(course.getAssignments().get(0).getScores().isEmpty());
    }

    // TEST DISPLAY SCORES
    @Test
    void testDisplayScores() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student);
        course.generateScores();

        course.displayScores();
    }

    // TEST TO SIMPLIFIED STRING
    @Test
    void testCourseToSimplifiedString() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 100);
        course.registerStudent(student);

        String result = course.toSimplifiedString();

        Assertions.assertTrue(result.contains(course.getCourseId()));
        Assertions.assertTrue(result.contains("Programming"));
        Assertions.assertTrue(result.contains("3.0"));
        Assertions.assertTrue(result.contains("Computer Science"));

        Assertions.assertFalse(result.contains("John Smith"));
        Assertions.assertFalse(result.contains("Quiz"));
        Assertions.assertFalse(result.contains("registeredStudents"));
        Assertions.assertFalse(result.contains("finalScores"));
    }

    // TEST TO STRING
    @Test
    void testCourseToString() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);
        course.registerStudent(student);

        String result = course.toString();

        Assertions.assertTrue(result.contains(course.getCourseId()));
        Assertions.assertTrue(result.contains("Programming"));
        Assertions.assertTrue(result.contains("3.0"));
        Assertions.assertTrue(result.contains("Computer Science"));
        Assertions.assertTrue(result.contains("Quiz"));
        Assertions.assertTrue(result.contains("Exam"));
        Assertions.assertTrue(result.contains(student.getStudentId()));
        Assertions.assertTrue(result.contains("John Smith"));
        Assertions.assertTrue(result.contains("true"));

        Assertions.assertFalse(result.contains("Montreal"));
        Assertions.assertFalse(result.contains("MALE"));
    }

    @Test
    void testCourseToStringInvalidWeight() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 20);
        course.addAssignment("Exam", 50);

        String result = course.toString();

        Assertions.assertTrue(result.contains("false"));
    }
}
