package game;

import game.exception.GameException;
import game.gamelevel.GameLevel;
import game.io.InputHandler;
import game.io.OutputHandler;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

public class Game2048 {

    private int moveCount = 0;

    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;
    private final GameBoard gameBoard;

    public Game2048(InputHandler inputHandler, OutputHandler outputHandler,
                    TilePositionStrategy tilePositionStrategy,
                    TileNumberStrategy tileNumberStrategy) {
        this.gameBoard = new GameBoard(tilePositionStrategy, tileNumberStrategy);
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
    }

    public void run() {
        GameLevel gameLevel = getGameLevel();
        gameBoard.initializeGame(gameLevel);

        outputHandler.showGameStartMessage();

        while (gameBoard.isInProgress()) {
            try {
                outputHandler.showGameStatus(gameBoard, moveCount);

                Direction directionToMoveTile = inputHandler.getMovingDirectionFromUser();

                actOnGameBoard(directionToMoveTile, gameLevel);
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        outputHandler.showGameStatus(gameBoard, moveCount);
        if (gameBoard.isCompleted()) {
            outputHandler.showGameCompletedMessage(gameLevel.getTargetNumber(), moveCount);
        }
        if (gameBoard.isFailed()) {
            outputHandler.showGameFailedMessage(gameLevel.getTargetNumber());
        }
    }

    private void actOnGameBoard(Direction directionToMoveTile, GameLevel gameLevel) {
        gameBoard.applyUserActionOnBoard(directionToMoveTile, gameLevel);

        if (gameBoard.isMovedThisTime()) {
            moveCount++;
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
