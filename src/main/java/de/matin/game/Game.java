package de.matin.game;

import de.matin.difficulty.DifficultyLevel;

import java.util.concurrent.ThreadLocalRandom;

public class Game {
    private int attempts = 0;
    private int guess;
    private DifficultyLevel difficultyLevel;
    private final int number;

    public Game(DifficultyLevel difficultyLevel) {
        this(difficultyLevel, ThreadLocalRandom.current().nextInt(1, 101));
    }

    public Game(DifficultyLevel difficultyLevel, int number) {
        this.difficultyLevel = difficultyLevel;
        this.number = number;
    }


    public static final String GREETING = """
            Welcome to the number guessing Game!
            I'm thinking of a number between 1 and 100.
            """;

    public static final String LEVELS = """
            Please select the difficulty level:
            1. Easy (10 chances)
            2. Medium (5 chances)
            3. Hard (3 chances)
            """;



    public boolean hasWon() {
        return number == guess;
    }

    public void checkGuess(int guess) {
        this.guess = guess;
        attempts++;

        if (guess > number) {
            System.out.println("Incorrect! The number is less than " + guess);
        } else if (guess < number) {
            System.out.println("Incorrect! The number is greater than " + guess);
        } else if(hasWon()) {
            printWinningMessage();
        } else {
            printLosingMessage();
        }
    }

    public void printWinningMessage() {
        System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
    }

    public void printLosingMessage() {
        System.out.println("Sorry! You have lost!");
    }

    public int getAttempts() {
        return attempts;
    }

    public int getGuess() {
        return guess;
    }

    public void setGuess(int guess) {
        this.guess = guess;
    }

    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public int getNumber() {
        return number;
    }

    public boolean isGameOver() {
        return hasWon() || attempts >= difficultyLevel.getMaxAttempts();
    }
}