package com.example.demo;

public class GameState {

    private int health;
    private int score;
    private boolean gameOver;
    private String message;

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
