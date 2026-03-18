package game;

import game.exception.GameException;
import game.gamelevel.GameLevel;
import game.io.InputHandler;
import game.io.OutputHandler;

import java.util.List;

public class Game2048 {

    private int gameStatus = 0; //0진행중, 1 성공, -1 실패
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
        GameLevel gameLevel = getGameLevel();
        gameBoard.initializeGame(gameLevel);

        outputHandler.showGameStartMessage();

        while (true) {
            try {
                outputHandler.showGameStatus(gameBoard, moveCount);

                String directionToMoveTile = inputHandler.getMovingDirectionFromUser();
                gameBoard.moveAndMergeTiles(directionToMoveTile);

                List<int[]> emptyTilePoints = gameBoard.extractEmptyTilePoints();

                updateGameStatus(emptyTilePoints);

                if (gameStatus == 1) {
                    outputHandler.showGameCompletedMessage(gameLevel.getTargetNumber());
                    return;
                }
                if (gameStatus == -1) {
                    outputHandler.showGameFailedMessage(gameLevel.getTargetNumber());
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

    private void updateGameStatus(List<int[]> emptyTilePoints) {
        if (gameBoard.isTargetNumberMade()) {
            gameStatus = 1;
        }

        if (emptyTilePoints.isEmpty() && gameBoard.isMergeableTilesNotExist()) {
            gameStatus = -1;
        }
    }
}
