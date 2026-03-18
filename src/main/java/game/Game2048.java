package game;

import java.util.*;

public class Game2048 {
    private static Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int moveCount = 0;
        int[][] board = new int[4][4];
        System.out.println("############# 2048 game start #############");
        int targetNumber = -1;

        Random random = new Random();
        int initialTileCount = 0;
        do {
            int row1 = random.nextInt(4);
            int col1 = random.nextInt(4);
            board[row1][col1] = 2;
            initialTileCount++;
        } while (initialTileCount < 2);

        while (targetNumber < 0) {
            System.out.println("Choose the number to make");
            System.out.println("1. 128");
            System.out.println("2. 256");
            System.out.println("3. 512");
            System.out.println("4. 1024");
            System.out.println("5. 2048");
            String level = SCANNER.nextLine();
            switch (level) {
                case "1" -> targetNumber = 128;
                case "2" -> targetNumber = 256;
                case "3" -> targetNumber = 512;
                case "4" -> targetNumber = 1024;
                case "5" -> targetNumber = 2048;
                case "test" -> targetNumber = 16;
                default -> {
                    System.out.println("잘못입력하셨습니다. 1~4 중 선택해주세요");
                }
            }
        }

        while (true) {
            if(moveCount > 0){
                System.out.println("Moves : " + moveCount);
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }

            String userInput = SCANNER.nextLine();
            boolean isActionsAccepted = false;
            switch (userInput) {
                case "w":
                    for (int j = 0; j < 4; j++) {
                        int targetEmptyRowIndex = 0;
                        int lastMergedRowIndex = -1;

                        for (int i = 0; i < 4; i++) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyRowIndex > 0 && board[targetEmptyRowIndex - 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex - 1) {
                                    board[targetEmptyRowIndex - 1][j] *= 2;
                                    board[i][j] = 0;
                                    lastMergedRowIndex = targetEmptyRowIndex - 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyRowIndex != i) {
                                        board[targetEmptyRowIndex][j] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyRowIndex++;
                                }
                            }
                        }
                    }
                    break;

                case "s":
                    for (int j = 0; j < 4; j++) {
                        int targetEmptyRowIndex = 3;
                        int lastMergedRowIndex = -1;

                        for (int i = 3; i >= 0; i--) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyRowIndex < 3 && board[targetEmptyRowIndex + 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex + 1) {
                                    board[targetEmptyRowIndex + 1][j] *= 2;
                                    board[i][j] = 0;
                                    lastMergedRowIndex = targetEmptyRowIndex + 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyRowIndex != i) {
                                        board[targetEmptyRowIndex][j] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyRowIndex--;
                                }
                            }
                        }
                    }
                    break;

                case "a":
                    for (int i = 0; i < 4; i++) {
                        int targetEmptyColIndex = 0;
                        int lastMergedColIndex = -1;

                        for (int j = 0; j < 4; j++) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyColIndex > 0 && board[i][targetEmptyColIndex - 1] == curNumber && lastMergedColIndex != targetEmptyColIndex - 1) {
                                    board[i][targetEmptyColIndex - 1] *= 2;
                                    board[i][j] = 0;
                                    lastMergedColIndex = targetEmptyColIndex - 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyColIndex != j) {
                                        board[i][targetEmptyColIndex] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyColIndex++;
                                }
                            }
                        }
                    }
                    break;

                case "d":
                    for (int i = 0; i < 4; i++) {
                        int targetEmptyColIndex = 3;
                        int lastMergedColIndex = -1;

                        for (int j = 3; j >= 0; j--) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyColIndex < 3 && board[i][targetEmptyColIndex + 1] == curNumber && lastMergedColIndex != targetEmptyColIndex + 1) {
                                    board[i][targetEmptyColIndex + 1] *= 2;
                                    board[i][j] = 0;
                                    lastMergedColIndex = targetEmptyColIndex + 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyColIndex != j) {
                                        board[i][targetEmptyColIndex] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyColIndex--;
                                }
                            }
                        }
                    }
                    break;
            }

            boolean isPlayable = false;
            boolean isMergable = false;
            int[] dx = {1, 0, -1, 0};
            int[] dy = {0, 1, 0, -1};
            List<int[]> emptyList = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == targetNumber) {
                        System.out.printf("You made %d!, Congratulations for clear this game.", targetNumber);
                        return;
                    }
                    if (board[i][j] == 0) {
                        isPlayable = true;
                        emptyList.add(new int[]{i, j});
                    }
                    if (!isMergable) {
                        for (int k = 0; k < dx.length; k++) {
                            int nx = i + dx[k];
                            int ny = j + dy[k];
                            if (nx >= 0 && nx < 4 && ny >= 0 && ny < 4) {
                                if (board[nx][ny] == board[i][j]) {
                                    isMergable = true;
                                }
                            }
                        }
                    }
                }
            }
            if (!isPlayable && !isMergable) {
                System.out.printf("Failed to make %d. game ended.", targetNumber);
                return;
            }
            if (isActionsAccepted) {
                moveCount++;
                Collections.shuffle(emptyList);
                int[] newNumberPosition = emptyList.getFirst();
                board[newNumberPosition[0]][newNumberPosition[1]] = 2;
            }

        }
    }
}
