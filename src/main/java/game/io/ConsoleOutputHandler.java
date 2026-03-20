package game.io;

import game.board.GameBoardManager;
import game.level.GameLevel;
import game.state.GameStatus;

public class ConsoleOutputHandler implements OutputHandler {

    @Override
    public void showGameStartMessage() {
        System.out.println("\n=================================");
        System.out.println("          2048 GAME START          ");
        System.out.println("=================================\n");
    }

    @Override
    public void showGameLevel() {
        System.out.println("Select game level to play:");
        for (GameLevel gameLevel : GameLevel.values()) {
            System.out.printf("  > %d. %s", gameLevel.ordinal() + 1, gameLevel.getDescription());
        }
        System.out.print("Input level: ");
    }

    @Override
    public void showSimpleMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showGameBoardWithStatus(GameBoardManager gameBoardManager, GameStatus gameStatus) {
        int totalMoveCount = gameStatus.getMoveCount();
        System.out.println("\n[ Moves : " + totalMoveCount + " ]");

        int size = gameBoardManager.getGameBoardSize();
        printHorizontalLine(size);

        for (int row = 0; row < size; row++) {
            System.out.print("|");
            for (int col = 0; col < size; col++) {
                int value = gameBoardManager.getValueAt(row, col);
                if (value == 0) {
                    System.out.printf("%5s ", ".");
                } else {
                    System.out.printf("%5d ", value);
                }
            }
            System.out.println("|");
        }

        printHorizontalLine(size);
        System.out.print("Direction (w, a, s, d): ");
    }

    @Override
    public void showGameCompletedMessage(int targetNumber, GameStatus gameStatus) {
        int totalMoveCount = gameStatus.getMoveCount();
        System.out.println("CLEAR!");
        System.out.printf("You made %d! Congratulations for clearing this game with %d moves.\n", targetNumber, totalMoveCount);
    }

    @Override
    public void showGameFailedMessage(int targetNumber) {
        System.out.println("### GAME OVER ### ");
        System.out.printf("Failed to make %d. No more moves available.\n", targetNumber);
    }

    private void printHorizontalLine(int size) {
        System.out.print("+");
        for (int i = 0; i < size * 6; i++) {
            System.out.print("-");
        }
        System.out.println("+");
    }
}