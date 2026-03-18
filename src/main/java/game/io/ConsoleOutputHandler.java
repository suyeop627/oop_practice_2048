package game.io;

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
    public void showGameStatus(int[][] board, int moveCount) {
        System.out.println("Moves : " + moveCount);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(board[i][j] + " ");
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
