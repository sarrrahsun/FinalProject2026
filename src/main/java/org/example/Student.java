package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
public class Student {
    @EqualsAndHashCode.Include
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    /**
     * registers the student for a given course
     * @param course the given course
     * @return true when the student becomes registered, false if they're already registered
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);
        course.getFinalScores().add(null);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        return true;
    }

    /**
     * removes a given course from a student's course list
     * @param course the given course
     * @return true if the given course is successfully removed, false if the student isn't registered in that course
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        int index = course.getRegisteredStudents().indexOf(this);
        course.getRegisteredStudents().remove(this);
        course.getFinalScores().remove(index);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }
        return true;
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentName = Util.toTitleCase(studentName);
        this.studentId = String.format("S%06d", nextId++);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * returns a simplified string of student fields
     * @return a simplified string of student fields
     */
    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", departmentName=").append(department.getDepartmentName()).append('\'');
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", address=").append(address);
        sb.append(", department=").append(department);
        sb.append(", registeredCourses=[");

        for (Course course : registeredCourses) {
            sb.append("Course{");
            sb.append("courseId='").append(course.getCourseId()).append('\'');
            sb.append(", courseName='").append(course.getCourseName()).append('\'');
            sb.append(", departmentName='").append(course.getDepartment().getDepartmentName()).append('\'');
            sb.append("} ");
        }

        sb.append(']');
        sb.append('}');
        return sb.toString();
    }

    /**
     * sets the given student name to titlecase
     * @param studentName the given student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
