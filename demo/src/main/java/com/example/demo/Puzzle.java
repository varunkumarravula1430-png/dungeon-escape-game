package com.example.demo;

public class Puzzle {

    private String question;
    private String answer;

    public Puzzle(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public boolean checkAnswer(String userAnswer) {
        return userAnswer != null &&
               userAnswer.trim().equalsIgnoreCase(answer);
    }
}
