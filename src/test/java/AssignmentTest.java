import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    // TEST FOR CALCULATE ASSIGNMENT AVERAGE
    @Test
    void testCalcAssignmentAverage1() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverage2() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(75);
        assignment.getScores().add(85);

        double expected = 80;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageConsecutiveNumbers() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(81);

        double expected = 80.5;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageHundred() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(100);

        double expected = 100;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageZero() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(0);
        assignment.getScores().add(0);
        assignment.getScores().add(0);

        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageOneNull() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageAllNull() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(null);
        assignment.getScores().add(null);

        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageEmpty() {
        Assignment assignment = new Assignment("Test", 20);

        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    @Test
    void testCalcAssignmentAverageOneZero() {
        Assignment assignment = new Assignment("Test", 20);

        assignment.getScores().add(0);
        assignment.getScores().add(100);

        double expected = 50;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

    // TEST FOR GENERATING RANDOM SCORES
    @Test
    void testGenerateRandomScore() {
        Assignment assignment = new Assignment("Quiz", 20);

        for (int i = 0; i < 100; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void testGenerateRandomScoreListSize() {
        Assignment assignment = new Assignment("Quiz", 20);

        for (int i = 0; i < 10; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        Assertions.assertEquals(10, assignment.getScores().size());
    }

    @Test
    void testGenerateRandomScoreEmptyList() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.generateRandomScore();

        Assertions.assertTrue(assignment.getScores().isEmpty());
    }

    @Test
    void testGenerateRandomScoreTwice() {
        Assignment assignment = new Assignment("Quiz", 20);

        for (int i = 0; i < 10; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();
        assignment.generateRandomScore();

        Assertions.assertEquals(10, assignment.getScores().size());

        for (Integer score : assignment.getScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    // TEST FOR TO STRING
    @Test
    void testAssignmentToString() {
        Assignment assignment = new Assignment("Quiz", 20);

        String result = assignment.toString();

        Assertions.assertTrue(result.contains(assignment.getAssignmentId()));
        Assertions.assertTrue(result.contains("Quiz"));
        Assertions.assertTrue(result.contains("weight=20.0"));
        Assertions.assertFalse(result.contains("scores"));
        Assertions.assertFalse(result.contains("nextId"));
    }
}