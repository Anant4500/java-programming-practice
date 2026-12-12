package conditionals;

public class ElseIfLadder {
    public static void main(String[] args) {

        int score = 75;
        char grade;

        if (score >= 90) {
            grade = 'A';
        }
        else if (score >= 75) {
            grade = 'B';
        }
        else if (score >= 60) {
            grade = 'C';
        }
        else if (score >= 50) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }

        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
    }
}