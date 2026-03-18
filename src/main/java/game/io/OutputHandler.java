package game.io;

import game.GameBoard;

public interface OutputHandler {

    void showGameStartMessage();

    void showGameLevel();

    void showSimpleMessage(String message);

    void showGameStatus(GameBoard board, int moveCount);

    void showGameCompletedMessage(int targetNumber, int moveCount);

    void showGameFailedMessage(int targetNumber);
}
