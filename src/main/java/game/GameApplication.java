package game;

import game.board.strategy.RandomTileNumberGenerator;
import game.board.strategy.RandomTilePositionSelector;
import game.config.GameConfig;
import game.io.ConsoleInputHandler;
import game.io.ConsoleOutputHandler;

public class GameApplication {
    public static void main(String[] args) {
        GameConfig config = new GameConfig(
                new ConsoleInputHandler(),
                new ConsoleOutputHandler(),
                new RandomTilePositionSelector(),
                new RandomTileNumberGenerator()
        );

        Game2048 game2048 = new Game2048(config);

        game2048.run();
    }
}