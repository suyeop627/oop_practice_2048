package game;

import game.board.GameBoardManager;
import game.config.GameConfig;
import game.direction.MoveDirection;
import game.exception.GameException;
import game.io.InputHandler;
import game.io.OutputHandler;
import game.level.GameLevel;
import game.state.GameStatus;

public class Game2048 {

    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;
    private final GameBoardManager gameBoardManager;
    private final GameStatus gameStatus;


    public Game2048(GameConfig gameConfig) {
        this.inputHandler = gameConfig.getInputHandler();
        this.outputHandler = gameConfig.getOutputHandler();
        this.gameBoardManager = new GameBoardManager(gameConfig.getTilePositionSelector(), gameConfig.getTileNumberGenerator());
        this.gameStatus = new GameStatus();
    }

    public void run() {
        GameLevel gameLevel = getGameLevelFromUser();
        gameBoardManager.initializeGame(gameLevel);

        outputHandler.showGameStartMessage();

        while (gameStatus.isInProgress()) {
            try {
                outputHandler.showGameBoardWithStatus(gameBoardManager, gameStatus);

                MoveDirection moveDirection = inputHandler.getMoveDirectionFromUser();

                boolean isMoved = gameBoardManager.applyOnGameBoard(moveDirection);

                gameStatus.updateWith(gameBoardManager, gameLevel, isMoved);

            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        outputHandler.showGameBoardWithStatus(gameBoardManager, gameStatus);

        if (gameStatus.isCompleted()) {
            outputHandler.showGameCompletedMessage(gameLevel.getTargetNumber(), gameStatus);
        }
        if (gameStatus.isFailed()) {
            outputHandler.showGameFailedMessage(gameLevel.getTargetNumber());
        }
    }

    private GameLevel getGameLevelFromUser() {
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