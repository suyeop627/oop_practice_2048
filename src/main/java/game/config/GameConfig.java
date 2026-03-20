package game.config;

import game.board.strategy.TileNumberGenerator;
import game.board.strategy.TilePositionSelector;
import game.io.InputHandler;
import game.io.OutputHandler;

public class GameConfig {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final TilePositionSelector tilePositionSelector;
    private final TileNumberGenerator tileNumberGenerator;

    public GameConfig(InputHandler inputHandler,
                      OutputHandler outputHandler,
                      TilePositionSelector tilePositionSelector,
                      TileNumberGenerator tileNumberGenerator) {
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.tilePositionSelector = tilePositionSelector;
        this.tileNumberGenerator = tileNumberGenerator;
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }

    public OutputHandler getOutputHandler() {
        return outputHandler;
    }

    public TilePositionSelector getTilePositionSelector() {
        return tilePositionSelector;
    }

    public TileNumberGenerator getTileNumberGenerator() {
        return tileNumberGenerator;
    }
}
