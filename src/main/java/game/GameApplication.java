package game;

import game.io.ConsoleInputHandler;
import game.io.ConsoleOutputHandler;
import game.io.OutputHandler;
import game.random.RandomTileNumberStrategy;
import game.random.RandomTilePositionStrategy;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

public class GameApplication {
    public static void main(String[] args) {
        ConsoleInputHandler inputHandler = new ConsoleInputHandler();
        OutputHandler outputHandler = new ConsoleOutputHandler();
        TilePositionStrategy tilePositionStrategy = new RandomTilePositionStrategy();
        TileNumberStrategy tileNumberStrategy = new RandomTileNumberStrategy();
        Game2048 game2048 = new Game2048(inputHandler, outputHandler, tilePositionStrategy, tileNumberStrategy);

        game2048.run();
    }
}