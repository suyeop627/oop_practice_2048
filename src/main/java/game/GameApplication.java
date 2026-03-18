package game;

import game.io.ConsoleInputHandler;
import game.io.ConsoleOutputHandler;
import game.io.OutputHandler;

public class GameApplication {
    public static void main(String[] args) {
        ConsoleInputHandler inputHandler = new ConsoleInputHandler();
        OutputHandler outputHandler = new ConsoleOutputHandler();
        Game2048 game2048 = new Game2048(inputHandler, outputHandler);
        game2048.run();
    }
}