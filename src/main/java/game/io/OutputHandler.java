package game.io;

import game.board.GameBoardManager;
import game.state.GameStatus;

public interface OutputHandler {

    void showGameStartMessage();

    void showGameLevel();

    void showSimpleMessage(String message);

    void showGameBoardWithStatus(GameBoardManager board, GameStatus gameStatus);

    void showGameCompletedMessage(int targetNumber, GameStatus gameStatus);

    void showGameFailedMessage(int targetNumber);
}
