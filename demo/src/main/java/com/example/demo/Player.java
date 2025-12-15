package com.example.demo;

public class Player {

    private String name;
    private int health;
    private int score;

    private int puzzlesSolved;
    private final int puzzlesRequired = 5;

    public Player(String name) {
        this.name = name;
        this.health = 100;
        this.score = 0;
        this.puzzlesSolved = 0;
    }

    public int getHealth() {
        return health;
    }

    public int getScore() {
        return score;
    }

    public int getPuzzlesSolved() {
        return puzzlesSolved;
    }

    public int getPuzzlesRequired() {
        return puzzlesRequired;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public void addScore(int points) {
        score += points;
    }

    public void solvePuzzle() {
        puzzlesSolved++;
    }
}
