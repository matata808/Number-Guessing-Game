package de.matin.game;

import de.matin.difficulty.DifficultyLevel;

public class Game {
    private int attempts =0;
    private int guess = 45;
    DifficultyLevel difficultyLevel;
    private final int number;
    public Game(DifficultyLevel difficultyLevel, int number ) {
        this.difficultyLevel = difficultyLevel;
        this.number = number;

    }

    public boolean hasWon()
    {
        return number == guess;
    }

    public boolean checkGuess(int guess) {
        this.guess = guess;
        return hasWon();
    }
}
