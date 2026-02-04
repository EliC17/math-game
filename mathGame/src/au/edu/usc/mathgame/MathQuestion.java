package au.edu.usc.mathgame;

import java.util.Random;

public class MathQuestion extends Question {
    private int val1;
    private int val2;
    private String operator;

    public MathQuestion(Random rand) {
        this.val1 = rand.nextInt(20);
        this.val2 = rand.nextInt(20);
        int questionType = rand.nextInt(4);

        if (questionType == 0) {
            operator = "+";
            answer = val1 + val2;
        } else if (questionType == 1) {
            operator = "-";
            answer = val1 - val2;
        } else if (questionType == 2) {
            operator = "*";
            answer = val1 * val2;
        } else if (questionType == 3) {
            operator = "/";
            answer = val1 / val2;
        }
    }

    public void showQuestion() {
        System.out.printf("What is %2d %s %2d? ", val1, operator, val2);
    }
}
