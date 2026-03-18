package game.io;

public interface OutputHandler {

    void showGameStartMessage();

    void showGameLevel();

    void showSimpleMessage(String message);

    void showGameStatus(int[][] board, int moveCount);

    void showGameCompletedMessage(int targetNumber);

    void showGameFailedMessage(int targetNumber);
}
