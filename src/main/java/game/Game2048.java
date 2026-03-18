package game;

import java.util.*;
import java.util.stream.IntStream;

public class Game2048 {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final int[][] BOARD = new int[4][4];

    private static int gameStatus = 0; //0진행중, 1 성공, -1 실패
    private static int targetNumber = -1;
    private static int moveCount = 0;

    public static void main(String[] args) {

        System.out.println("############# 2048 game start #############");
        int targetNumber = askTargetNumber();
        assignInitialTile();

        while (true) {
            showBoard();

            String directionToMoveTile = getUserActionForMovingTiles();
            boolean isTileMoved = moveAndMergeTiles(directionToMoveTile);

            List<int[]> emptyTilePoints = extractEmptyTilePoints();

            updateGameStatus(emptyTilePoints);

            if (gameStatus == 1) {
                System.out.printf("You made %d!, Congratulations for clear this game.", targetNumber);
                return;
            }
            if (gameStatus == -1) {
                System.out.printf("Failed to make %d. game ended.", targetNumber);
                return;
            }
            if (isTileMoved) {
                moveCount++;
                assignNewNumberTile(emptyTilePoints);
            }
        }
    }

    private static void showBoard() {
        if (moveCount > 0) {
            System.out.println("Moves : " + moveCount);
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(BOARD[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static int askTargetNumber() {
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
        return targetNumber;
    }


    private static boolean moveAndMergeTiles(String direction) {
        boolean isTileMoved = false;
        switch (direction) {
            case "w":
                for (int j = 0; j < 4; j++) {
                    int targetEmptyRowIndex = 0;
                    int lastMergedRowIndex = -1;

                    for (int i = 0; i < 4; i++) {
                        if (BOARD[i][j] != 0) {
                            int curNumber = BOARD[i][j];
                            if (targetEmptyRowIndex > 0 && BOARD[targetEmptyRowIndex - 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex - 1) {
                                BOARD[targetEmptyRowIndex - 1][j] *= 2;
                                BOARD[i][j] = 0;
                                lastMergedRowIndex = targetEmptyRowIndex - 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    BOARD[targetEmptyRowIndex][j] = curNumber;
                                    BOARD[i][j] = 0;
                                    isTileMoved = true;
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
                        if (BOARD[i][j] != 0) {
                            int curNumber = BOARD[i][j];
                            if (targetEmptyRowIndex < 3 && BOARD[targetEmptyRowIndex + 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex + 1) {
                                BOARD[targetEmptyRowIndex + 1][j] *= 2;
                                BOARD[i][j] = 0;
                                lastMergedRowIndex = targetEmptyRowIndex + 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    BOARD[targetEmptyRowIndex][j] = curNumber;
                                    BOARD[i][j] = 0;
                                    isTileMoved = true;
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
                        if (BOARD[i][j] != 0) {
                            int curNumber = BOARD[i][j];
                            if (targetEmptyColIndex > 0 && BOARD[i][targetEmptyColIndex - 1] == curNumber && lastMergedColIndex != targetEmptyColIndex - 1) {
                                BOARD[i][targetEmptyColIndex - 1] *= 2;
                                BOARD[i][j] = 0;
                                lastMergedColIndex = targetEmptyColIndex - 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    BOARD[i][targetEmptyColIndex] = curNumber;
                                    BOARD[i][j] = 0;
                                    isTileMoved = true;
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
                        if (BOARD[i][j] != 0) {
                            int curNumber = BOARD[i][j];
                            if (targetEmptyColIndex < 3 && BOARD[i][targetEmptyColIndex + 1] == curNumber && lastMergedColIndex != targetEmptyColIndex + 1) {
                                BOARD[i][targetEmptyColIndex + 1] *= 2;
                                BOARD[i][j] = 0;
                                lastMergedColIndex = targetEmptyColIndex + 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    BOARD[i][targetEmptyColIndex] = curNumber;
                                    BOARD[i][j] = 0;
                                    isTileMoved = true;
                                }
                                targetEmptyColIndex--;
                            }
                        }
                    }
                }
                break;
        }
        return isTileMoved;
    }

    private static List<int[]> extractEmptyTilePoints() {
        List<int[]> emptyTilePoints = new ArrayList<>();
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (BOARD[row][col] == 0) {
                    emptyTilePoints.add(new int[]{row, col});
                }
            }
        }

        return emptyTilePoints;
    }

    private static void assignNewNumberTile(List<int[]> emptyList) {
        Collections.shuffle(emptyList);
        int[] newNumberPosition = emptyList.getFirst();
        BOARD[newNumberPosition[0]][newNumberPosition[1]] = 2;
    }

    private static boolean isMergeableTilesNotExist() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (canMergeWithAdjacent(row, col, BOARD)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static String getUserActionForMovingTiles() {
        return SCANNER.nextLine();
    }


    private static boolean canMergeWithAdjacent(int i, int j, int[][] board) {
        boolean isMergeable = false;
        for (int k = 0; k < DIRECTIONS.length; k++) {
            int nx = i + DIRECTIONS[k][0];
            int ny = j + DIRECTIONS[k][1];
            if (nx >= 0 && nx < 4 && ny >= 0 && ny < 4) {
                if (board[nx][ny] == board[i][j]) {
                    isMergeable = true;
                    break;
                }
            }
        }
        return isMergeable;
    }

    private static void updateGameStatus(List<int[]> emptyTilePoints) {
        if (isTargetNumberMade()) {
            gameStatus = 1;
        }

        if (emptyTilePoints.isEmpty() && isMergeableTilesNotExist()) {
            gameStatus = -1;
        }
    }

    private static boolean isTargetNumberMade() {
        return Arrays.stream(BOARD)
                .flatMapToInt(IntStream::of)
                .anyMatch(number -> number == targetNumber);
    }

    private static void assignInitialTile() {
        Random random = new Random();
        int assignedTimeCount = 0;
        do {
            int row = random.nextInt(4);
            int col = random.nextInt(4);
            if (BOARD[row][col] == 0) {
                BOARD[row][col] = 2;
                assignedTimeCount++;
            }
        } while (assignedTimeCount < 2);
    }
}
