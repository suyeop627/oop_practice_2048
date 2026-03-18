package game;

import game.exception.GameException;
import game.io.InputHandler;
import game.io.OutputHandler;

import java.util.*;

public class Game2048 {

    private int gameStatus = 0; //0진행중, 1 성공, -1 실패
    private int targetNumber = -1;
    private int moveCount = 0;

    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;
    private final GameBoard gameBoard;

    public Game2048(InputHandler inputHandler, OutputHandler outputHandler) {
        this.gameBoard = new GameBoard();
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
    }

    public void run() {
        targetNumber = getTargetNumber();
        gameBoard.initializeGame(targetNumber);

        outputHandler.showGameStartMessage();

        while (true) {
            try {
                outputHandler.showGameStatus(gameBoard, moveCount);

                String directionToMoveTile = inputHandler.getMovingDirectionFromUser();
                gameBoard.moveAndMergeTiles(directionToMoveTile);

                List<int[]> emptyTilePoints = gameBoard.extractEmptyTilePoints();

                updateGameStatus(emptyTilePoints);

                if (gameStatus == 1) {
                    outputHandler.showGameCompletedMessage(targetNumber);
                    return;
                }
                if (gameStatus == -1) {
                    outputHandler.showGameFailedMessage(targetNumber);
                    return;
                }
                if (gameBoard.isMovedThisTime()) {
                    moveCount++;
                    gameBoard.assignNewNumberTile(emptyTilePoints);
                }
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private int getTargetNumber() {
        while (targetNumber < 0) {
            try {
                outputHandler.showGameLevel();
                targetNumber = inputHandler.getTargetNumberFromUser();
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return targetNumber;
    }

    private void updateGameStatus(List<int[]> emptyTilePoints) {
        if (gameBoard.isTargetNumberMade()) {
            gameStatus = 1;
        }

        if (emptyTilePoints.isEmpty() && gameBoard.isMergeableTilesNotExist()) {
            gameStatus = -1;
        }
    }
}
