package game;

import game.exception.GameException;
import game.gamelevel.GameLevel;
import game.io.InputHandler;
import game.io.OutputHandler;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

public class Game2048 {

    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;
    private final GameBoard gameBoard;
    private final GameState gameState;


    public Game2048(InputHandler inputHandler, OutputHandler outputHandler,
                    TilePositionStrategy tilePositionStrategy,
                    TileNumberStrategy tileNumberStrategy) {
        this.gameBoard = new GameBoard(tilePositionStrategy, tileNumberStrategy);
        this.gameState = new GameState();
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
    }

    public void run() {
        GameLevel gameLevel = getGameLevel();
        gameBoard.initializeGameBoard(gameLevel);

        outputHandler.showGameStartMessage();

        while (gameState.isInProgress()) {
            try {
                outputHandler.showGameState(gameBoard, gameState);

                Direction directionToMoveTile = inputHandler.getMovingDirectionFromUser();

                boolean isMoved = gameBoard.applyUserActionOnBoard(directionToMoveTile);

                gameState.updateWith(gameBoard, gameLevel, isMoved);

            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        outputHandler.showGameState(gameBoard, gameState);

        if (gameState.isCompleted()) {
            outputHandler.showGameCompletedMessage(gameLevel.getTargetNumber(), gameState);
        }
        if (gameState.isFailed()) {
            outputHandler.showGameFailedMessage(gameLevel.getTargetNumber());
        }
    }

    private GameLevel getGameLevel() {
        while (true) {
            try {
                outputHandler.showGameLevel();
                return inputHandler.getGameLevelFromUser();
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}