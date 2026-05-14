package de.matin;


import de.matin.difficulty.DifficultyLevel;
import de.matin.game.Game;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(Game.GREETING);
        System.out.println(Game.LEVELS);
        int choice = scanner.nextInt();

        DifficultyLevel difficultyLevel = null;

        switch(choice){
            case 1 -> difficultyLevel = DifficultyLevel.EASY;
            case 2 -> difficultyLevel = DifficultyLevel.MEDIUM;
            case 3 -> difficultyLevel = DifficultyLevel.HARD;
            default -> System.out.println("invalid choice");
        }

        Game game = new Game(difficultyLevel);

        System.out.println("Great! You have selected " + difficultyLevel + " difficulty.");

        System.out.println("Let's start the game!");
        while(!game.isGameOver()){
            System.out.println("Enter your guess");
            int guess = scanner.nextInt();
            game.checkGuess(guess);

        }
        if(!game.hasWon()){
            game.printLosingMessage();
        }
        scanner.close();


    }
}