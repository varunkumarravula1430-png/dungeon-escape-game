package com.example.demo;

public class Room {

    private String description;
    private boolean hasEnemy;
    private boolean enemyDefeated;
    private boolean hasPuzzle;

    public Room(String description, boolean hasEnemy, boolean hasPuzzle) {
        this.description = description;
        this.hasEnemy = hasEnemy;
        this.hasPuzzle = hasPuzzle;
        this.enemyDefeated = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean hasEnemy() {
        return hasEnemy && !enemyDefeated;
    }

    public void defeatEnemy() {
        enemyDefeated = true;
    }

    public boolean hasPuzzle() {
        return hasPuzzle;
    }
}
