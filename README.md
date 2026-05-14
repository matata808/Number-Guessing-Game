A simple Java console game where the player tries to guess a randomly generated number between 1 and 100.

## Features

- Random number generation from 1 to 100
- Three difficulty levels:
  - Easy: 10 attempts
  - Medium: 5 attempts
  - Hard: 3 attempts
- Console-based user input
- Feedback after each guess
- Basic JUnit tests

## Technologies

- Java 17
- Maven
- JUnit 5

## How to Run

Clone the repository:

```bash
git clone https://github.com/matata808/Number-Guessing-Game.git
cd Number-Guessing-Game
````

Run the project with Maven:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="de.matin.Main"
```

If your IDE is configured with Maven, you can also run:

```text
src/main/java/de/matin/Main.java
```

directly from the IDE.

## How to Play

1. Start the program.
2. Select a difficulty level:

   * `1` for Easy
   * `2` for Medium
   * `3` for Hard
3. Enter your guesses.
4. The game tells you whether the correct number is higher or lower.
5. You win if you guess the number before running out of attempts.

## Example

```text
Welcome to the number guessing Game!
I'm thinking of a number between 1 and 100.

Please select the difficulty level:
1. Easy (10 chances)
2. Medium (5 chances)
3. Hard (3 chances)

Great! You have selected EASY difficulty.
Let's start the game!
Enter your guess
50
Incorrect! The number is less than 50
```

## Project Structure

```text
src
├── main
│   └── java
│       └── de
│           └── matin
│               ├── Main.java
│               ├── difficulty
│               │   └── DifficultyLevel.java
│               └── game
│                   └── Game.java
└── test
    └── java
        └── de
            └── matin
                └── difficulty
                    └── DifficultyLevelTest.java
```

## Tests

Run tests with:

```bash
mvn test
```

## What I Learned

This project helped me practice:

* Java classes and objects
* Constructors and constructor chaining
* Enums
* Basic game logic
* Loops and conditionals
* Console input with `Scanner`
* Unit testing with JUnit

## Future Improvements

* Handle invalid input more safely
* Add more tests for winning, losing, and guessing behavior
* Separate console output from game logic
* Improve formatting of messages
* Add replay functionality
* Add a proper Maven run plugin configuration

## Author

Created by [matata808](https://github.com/matata808)

