import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    // TEST REGISTER COURSE
    @Test
    void testRegisterCourse() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        boolean result = student.registerCourse(course);

        Assertions.assertTrue(result);
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
    }

    @Test
    void testRegisterDuplicateCourse() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);
        boolean result = student.registerCourse(course);

        Assertions.assertFalse(result);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
    }

    @Test
    void testRegisterMultipleCourses() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course1 = new Course("Programming", 3, department);
        Course course2 = new Course("Mathematics", 3, department);

        student.registerCourse(course1);
        student.registerCourse(course2);

        Assertions.assertEquals(2, student.getRegisteredCourses().size());
        Assertions.assertTrue(student.getRegisteredCourses().contains(course1));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course2));
    }

    @Test
    void testRegisterCourseWithAssignments() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Exam", 60);

        student.registerCourse(course);

        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertNull(course.getAssignments().get(1).getScores().get(0));
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    // TEST DROP COURSE
    @Test
    void testDropCourse() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);
        boolean result = student.dropCourse(course);

        Assertions.assertTrue(result);
        Assertions.assertFalse(student.getRegisteredCourses().contains(course));
        Assertions.assertFalse(course.getRegisteredStudents().contains(student));
    }

    @Test
    void testDropUnregisteredCourse() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        boolean result = student.dropCourse(course);

        Assertions.assertFalse(result);
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
        Assertions.assertTrue(course.getRegisteredStudents().isEmpty());
    }

    @Test
    void testDropCourseTwice() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);
        student.dropCourse(course);

        Assertions.assertFalse(student.dropCourse(course));
    }

    @Test
    void testDropCourseRemovesScores() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 100);

        student.registerCourse(course);
        student.dropCourse(course);

        Assertions.assertTrue(course.getAssignments().get(0).getScores().isEmpty());
        Assertions.assertTrue(course.getFinalScores().isEmpty());
    }

    @Test
    void testDropOneOfMultipleCourses() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course1 = new Course("Programming", 3, department);
        Course course2 = new Course("Mathematics", 3, department);

        student.registerCourse(course1);
        student.registerCourse(course2);

        student.dropCourse(course1);

        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertFalse(student.getRegisteredCourses().contains(course1));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course2));
    }

    @Test
    void testDropCourseKeepsOtherStudentScores() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student1 = new Student("John Smith", Student.Gender.MALE, address, department);
        Student student2 = new Student("Jane Doe", Student.Gender.FEMALE, address, department);
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Exam", 100);

        student1.registerCourse(course);
        student2.registerCourse(course);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(0).getScores().set(1, 95);

        course.getFinalScores().set(0, 80);
        course.getFinalScores().set(1, 95);

        student1.dropCourse(course);

        Assertions.assertEquals(1, course.getRegisteredStudents().size());
        Assertions.assertEquals(student2, course.getRegisteredStudents().get(0));
        Assertions.assertEquals(95, course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(95, course.getFinalScores().get(0));
    }

    // TEST SIMPLIFIED TO STRING
    @Test
    void testStudentToSimplifiedString() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);

        String result = student.toSimplifiedString();

        Assertions.assertTrue(result.contains(student.getStudentId()));
        Assertions.assertTrue(result.contains("John Smith"));
        Assertions.assertTrue(result.contains("Computer Science"));

        Assertions.assertFalse(result.contains("MALE"));
        Assertions.assertFalse(result.contains("Montreal"));
        Assertions.assertFalse(result.contains("Programming"));
    }

    // TEST TO STRING
    @Test
    void testStudentToString() {
        Address address = new Address(123, "Main", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        Student student = new Student("John Smith", Student.Gender.MALE, address, department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);

        String result = student.toString();

        Assertions.assertTrue(result.contains(student.getStudentId()));
        Assertions.assertTrue(result.contains("John Smith"));
        Assertions.assertTrue(result.contains("MALE"));
        Assertions.assertTrue(result.contains("Montreal"));
        Assertions.assertTrue(result.contains("Computer Science"));
        Assertions.assertTrue(result.contains(course.getCourseId()));
        Assertions.assertTrue(result.contains("Programming"));
    }
}
