package game;

import java.util.*;
import java.util.stream.IntStream;

public class GameBoard {
    public static final Random RANDOM = new Random();
    private final int[][] board = new int[4][4];
    private int targetNumber = -1;
    private final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private boolean movedThisTime = false;

    public void initializeGame(int targetNumber) {
        assignInitialTile();
        this.targetNumber = targetNumber;
    }

    public void assignInitialTile() {
        int assignedTimeCount = 0;
        do {
            int row = RANDOM.nextInt(4);
            int col = RANDOM.nextInt(4);
            if (board[row][col] == 0) {
                board[row][col] = 2;
                assignedTimeCount++;
            }
        } while (assignedTimeCount < 2);
    }


    public void moveAndMergeTiles(String direction) {
        movedThisTime = false;
        switch (direction) {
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
                                movedThisTime = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    board[targetEmptyRowIndex][j] = curNumber;
                                    board[i][j] = 0;
                                    movedThisTime = true;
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
                                movedThisTime = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    board[targetEmptyRowIndex][j] = curNumber;
                                    board[i][j] = 0;
                                    movedThisTime = true;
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
                                movedThisTime = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    board[i][targetEmptyColIndex] = curNumber;
                                    board[i][j] = 0;
                                    movedThisTime = true;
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
                                movedThisTime = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    board[i][targetEmptyColIndex] = curNumber;
                                    board[i][j] = 0;
                                    movedThisTime = true;
                                }
                                targetEmptyColIndex--;
                            }
                        }
                    }
                }
                break;
        }
    }


    public List<int[]> extractEmptyTilePoints() {
        List<int[]> emptyTilePoints = new ArrayList<>();
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] == 0) {
                    emptyTilePoints.add(new int[]{row, col});
                }
            }
        }

        return emptyTilePoints;
    }

    public boolean isMovedThisTime() {
        return movedThisTime;
    }

    public void assignNewNumberTile(List<int[]> emptyList) {
        Collections.shuffle(emptyList);
        int[] newNumberPosition = emptyList.getFirst();
        board[newNumberPosition[0]][newNumberPosition[1]] = 2;
    }


    public boolean isMergeableTilesNotExist() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (canMergeWithAdjacent(row, col, board)) {
                    return false;
                }
            }
        }
        return true;
    }


    private boolean canMergeWithAdjacent(int i, int j, int[][] board) {
        boolean isMergeable = false;
        for (int k = 0; k < directions.length; k++) {
            int nx = i + directions[k][0];
            int ny = j + directions[k][1];
            if (nx >= 0 && nx < 4 && ny >= 0 && ny < 4) {
                if (board[nx][ny] == board[i][j]) {
                    isMergeable = true;
                    break;
                }
            }
        }
        return isMergeable;
    }

    public boolean isTargetNumberMade() {
        return Arrays.stream(board)
                .flatMapToInt(IntStream::of)
                .anyMatch(number -> number == targetNumber);
    }

    public int getNumberIn(int i, int j) {
        return board[i][j];
    }
}
