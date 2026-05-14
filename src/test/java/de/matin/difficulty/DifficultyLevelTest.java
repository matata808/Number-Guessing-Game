package de.matin.difficulty;

import de.matin.game.Game;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DifficultyLevelTest {



    @Test
    void testsDifficultyLevelEasy(){

        Assertions.assertEquals(10,DifficultyLevel.EASY.getMaxAttempts());
    }

    @Test
    void testsDifficultyLevelMedium(){

        Assertions.assertEquals(5,DifficultyLevel.MEDIUM.getMaxAttempts());
    }


    @Test
    void testsDifficultyLevelHard(){

        Assertions.assertEquals(3,DifficultyLevel.HARD.getMaxAttempts());
    }


    @Test
    void name() {
        //ARRANGE
        Game game = new Game(DifficultyLevel.EASY,45);
        //ACT
        game.checkGuess(45);
        //ASSERT
        Assertions.assertTrue(game.hasWon());

    }
}

