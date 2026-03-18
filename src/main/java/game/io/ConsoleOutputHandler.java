package game.io;

import game.GameBoard;

public class ConsoleOutputHandler implements OutputHandler {

    @Override
    public void showGameStartMessage() {
        System.out.println("############# 2048 game start #############");
    }

    @Override
    public void showGameLevel() {
        System.out.println("Choose the number to make");
        System.out.println("1. 128");
        System.out.println("2. 256");
        System.out.println("3. 512");
        System.out.println("4. 1024");
        System.out.println("5. 2048");
    }

    @Override
    public void showSimpleMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showGameStatus(GameBoard board, int moveCount) {
        System.out.println("Moves : " + moveCount);

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                System.out.print(board.getNumberIn(row, col) + " ");
            }
            System.out.println();
        }
    }

    @Override
    public void showGameCompletedMessage(int targetNumber) {
        System.out.printf("You made %d!, Congratulations for clear this game.", targetNumber);
    }
    @Override
    public void showGameFailedMessage(int targetNumber) {
        System.out.printf("Failed to make %d. game ended.", targetNumber);
    }
}
