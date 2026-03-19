package game.io;

import game.GameBoard;
import game.GameState;
import game.gamelevel.GameLevel;

public class ConsoleOutputHandler implements OutputHandler {

    @Override
    public void showGameStartMessage() {
        System.out.println("############# 2048 game start #############");
    }

    @Override
    public void showGameLevel() {
        System.out.println("Select game level to play.");
        for (GameLevel gameLevel : GameLevel.values()) {
            System.out.printf(
                    "> %d. %s",
                    gameLevel.ordinal() + 1,
                    gameLevel.getDescription()
            );
        }
    }

    @Override
    public void showSimpleMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showGameState(GameBoard gameBoard, GameState gameState) {
        int totalMoveCount = gameState.getMoveCount();
        System.out.println("Moves : " + totalMoveCount);

        for (int row = 0; row < gameBoard.getSize(); row++) {
            for (int col = 0; col < gameBoard.getSize(); col++) {
                System.out.print(gameBoard.getValueAt(row, col) + " ");
            }
            System.out.println();
        }
    }

    @Override
    public void showGameCompletedMessage(int targetNumber, GameState gameState) {
        int totalMoveCount = gameState.getMoveCount();
        System.out.printf("You made %d!, Congratulations for clear this game with %d moves.", targetNumber, totalMoveCount);
    }

    @Override
    public void showGameFailedMessage(int targetNumber) {
        System.out.printf("Failed to make %d. game ended.", targetNumber);
    }
}
