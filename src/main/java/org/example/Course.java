package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {
    @EqualsAndHashCode.Include
    private String courseId;

    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    /**
     * checks if the assignment weight is valid
     * @return true if it is, false if it isn't
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return sum == 100;
    }

    /**
     * registers a given student in a course (adds student to course list)
     * @param student the given student
     * @return true if student is successfully registered, false if not
     */
    public boolean registerStudent(Student student) {
        return student.registerCourse(this);
    }

    /**
     * calculates a students average
     * @return an array with the student's averages
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    sum += score * (assignment.getWeight() / 100);
                }
            }
            averages[i] = (int) Math.round(sum);
        }
        return averages;
    }

    /**
     * adds a given assignment with a given weight to a student
     * @param assignmentName the given assignment
     * @param weight the given weight
     * @return true if added successfully, false if not
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * generates scores for averages
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * displays a student's course, assignment, name, final score, and average
     */
    public void displayScores() {
        System.out.printf("Course: %s (%s)\n", courseName, courseId);

        System.out.printf("%-25s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }

        System.out.printf("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-25s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15d", assignment.getScores().get(i));
            }

            System.out.printf("%15d\n", finalScores.get(i));
        }

        System.out.printf("%-25s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }

        System.out.println();
    }

    /**
     * returns a simplified string of course fields
     * @return a simplified string of course fields
     */
    public String toSimplifiedString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", departmentName=").append(department.getDepartmentName());
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", department=").append(department.getDepartmentName());
        sb.append(", assignments=").append(assignments);
        sb.append(", registeredStudents=[");

        for (Student student : registeredStudents) {
            sb.append(student.toSimplifiedString()).append(" ");
        }
        sb.append(']');
        sb.append("\nValid assignment weight: ").append(isAssignmentWeightValid());
        sb.append('}');
        return sb.toString();
    }

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * sets given course name to titlecase
     * @param courseName the given course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}
