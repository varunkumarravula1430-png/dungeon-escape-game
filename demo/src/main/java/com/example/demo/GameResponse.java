package com.example.demo;

public class GameResponse {

    private String message;
    private int health;
    private int score;
    private boolean puzzle;
    private boolean gameOver;
    private int puzzlesSolved;
    private int puzzlesRequired;

    public GameResponse(String message, Player player, boolean puzzle, boolean gameOver) {
        this.message = message;
        this.health = player.getHealth();
        this.score = player.getScore();
        this.puzzle = puzzle;
        this.gameOver = gameOver;
        this.puzzlesSolved = player.getPuzzlesSolved();
        this.puzzlesRequired = player.getPuzzlesRequired();
    }

    public String getMessage() { return message; }
    public int getHealth() { return health; }
    public int getScore() { return score; }
    public boolean isPuzzle() { return puzzle; }
    public boolean isGameOver() { return gameOver; }
    public int getPuzzlesSolved() { return puzzlesSolved; }
    public int getPuzzlesRequired() { return puzzlesRequired; }
}
