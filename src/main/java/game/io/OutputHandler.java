package game.io;

import game.GameBoard;
import game.GameState;

public interface OutputHandler {

    void showGameStartMessage();

    void showGameLevel();

    void showSimpleMessage(String message);

    void showGameState(GameBoard board, GameState gameState);

    void showGameCompletedMessage(int targetNumber, GameState gameState);

    void showGameFailedMessage(int targetNumber);
}
