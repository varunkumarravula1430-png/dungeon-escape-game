package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class GameService {

    private Player player;

    private boolean puzzleActive = false;
    private int doorIndex = 0;
    private Puzzle currentPuzzle;

    private final Puzzle[] puzzles = {
        new Puzzle("Is 'level' a palindrome? (yes/no)", "yes"),
        new Puzzle("What is 12 + 8?", "20"),
        new Puzzle("Which number is even? 7 or 10?", "10"),
        new Puzzle("Which animal is called the king of the jungle?", "lion"),
        new Puzzle("What is the capital of India?", "delhi")
    };

    public void startGame(String name) {
        player = new Player(name);
        puzzleActive = false;
        doorIndex = 0;
    }

    public GameResponse play() {

        if (player == null) {
            return new GameResponse(
                "Start the game first!",
                new Player("temp"),
                false,
                false
            );
        }

        if (player.isDead()) {
            return new GameResponse(
                "☠️ You are dead. Game Over!",
                player,
                false,
                true
            );
        }

        // 🏆 ESCAPE CONDITION
        if (doorIndex >= puzzles.length) {
            return new GameResponse(
                "🏆 All doors unlocked! You ESCAPED the dungeon!",
                player,
                false,
                true
            );
        }

        // 🚫 BLOCK UNTIL PUZZLE SOLVED
        if (puzzleActive) {
            return new GameResponse(
                "🧩 Solve the puzzle to open Door " + (doorIndex + 1),
                player,
                true,
                false
            );
        }

        // 🚪 NEXT DOOR → NEXT PUZZLE
        puzzleActive = true;
        currentPuzzle = puzzles[doorIndex];

        return new GameResponse(
            "🚪 Door " + (doorIndex + 1) + " is locked!\n🧩 " + currentPuzzle.getQuestion(),
            player,
            true,
            false
        );
    }

    public GameResponse solvePuzzle(String answer) {

        if (!puzzleActive) {
            return new GameResponse(
                "There is no puzzle to solve.",
                player,
                false,
                false
            );
        }

        if (currentPuzzle.checkAnswer(answer)) {
            puzzleActive = false;
            doorIndex++;
            player.solvePuzzle();
            player.addScore(10);

            return new GameResponse(
                "✅ Correct! Door unlocked. Move forward.",
                player,
                false,
                false
            );
        } else {
            player.takeDamage(5);

            return new GameResponse(
                "❌ Wrong answer! -5 HP. Try again.",
                player,
                true,
                false
            );
        }
    }
}
