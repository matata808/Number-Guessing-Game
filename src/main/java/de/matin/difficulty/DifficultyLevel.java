package de.matin.difficulty;

public enum DifficultyLevel {

    EASY(10),
    MEDIUM(5),
    HARD(3);

    private final int maxAttempts;

    DifficultyLevel(int maxAttempts){
        this.maxAttempts = maxAttempts;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

}