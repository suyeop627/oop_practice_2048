package game;

import game.gamelevel.GameLevel;

import java.util.*;
import java.util.stream.IntStream;

public class GameBoard {
    public static final Random RANDOM = new Random();
    private int[][] board;
    private GameLevel gameLevel;
    private final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private boolean movedThisTime = false;

    public void initializeGame(GameLevel gameLevel) {
        int size = gameLevel.getLengthOfSide();
        board = new int[size][size];

        this.gameLevel = gameLevel;

        assignInitialTile();

    }

    public void assignInitialTile() {
        int assignedTimeCount = 0;
        do {
            int row = RANDOM.nextInt(gameLevel.getLengthOfSide());
            int col = RANDOM.nextInt(gameLevel.getLengthOfSide());
            if (board[row][col] == 0) {
                board[row][col] = 2;
                assignedTimeCount++;
            }
        } while (assignedTimeCount < 2);
    }


    public void moveAndMergeTiles(String direction) {
        movedThisTime = false;
        int boardSize = board.length;
        switch (direction) {
            case "w":
                for (int col = 0; col < boardSize; col++) {
                    int targetEmptyRowIndex = 0;
                    int lastMergedRowIndex = -1;

                    for (int row = 0; row < boardSize; row++) {
                        if (board[row][col] != 0) {
                            int curNumber = board[row][col];
                            if (targetEmptyRowIndex > 0 && board[targetEmptyRowIndex - 1][col] == curNumber && lastMergedRowIndex != targetEmptyRowIndex - 1) {
                                board[targetEmptyRowIndex - 1][col] *= 2;
                                board[row][col] = 0;
                                lastMergedRowIndex = targetEmptyRowIndex - 1;
                                movedThisTime = true;
                            } else {
                                if (targetEmptyRowIndex != row) {
                                    board[targetEmptyRowIndex][col] = curNumber;
                                    board[row][col] = 0;
                                    movedThisTime = true;
                                }
                                targetEmptyRowIndex++;
                            }
                        }
                    }
                }
                break;

            case "s":
                for (int col = 0; col < boardSize; col++) {
                    int targetEmptyRowIndex = boardSize - 1;
                    int lastMergedRowIndex = -1;

                    for (int row = boardSize - 1; row >= 0; row--) {
                        if (board[row][col] != 0) {
                            int curNumber = board[row][col];
                            if (targetEmptyRowIndex < boardSize - 1 && board[targetEmptyRowIndex + 1][col] == curNumber && lastMergedRowIndex != targetEmptyRowIndex + 1) {
                                board[targetEmptyRowIndex + 1][col] *= 2;
                                board[row][col] = 0;
                                lastMergedRowIndex = targetEmptyRowIndex + 1;
                                movedThisTime = true;
                            } else {
                                if (targetEmptyRowIndex != row) {
                                    board[targetEmptyRowIndex][col] = curNumber;
                                    board[row][col] = 0;
                                    movedThisTime = true;
                                }
                                targetEmptyRowIndex--;
                            }
                        }
                    }
                }
                break;

            case "a":
                for (int row = 0; row < boardSize; row++) {
                    int targetEmptyColIndex = 0;
                    int lastMergedColIndex = -1;

                    for (int col = 0; col < boardSize; col++) {
                        if (board[row][col] != 0) {
                            int curNumber = board[row][col];
                            if (targetEmptyColIndex > 0 && board[row][targetEmptyColIndex - 1] == curNumber && lastMergedColIndex != targetEmptyColIndex - 1) {
                                board[row][targetEmptyColIndex - 1] *= 2;
                                board[row][col] = 0;
                                lastMergedColIndex = targetEmptyColIndex - 1;
                                movedThisTime = true;
                            } else {
                                if (targetEmptyColIndex != col) {
                                    board[row][targetEmptyColIndex] = curNumber;
                                    board[row][col] = 0;
                                    movedThisTime = true;
                                }
                                targetEmptyColIndex++;
                            }
                        }
                    }
                }
                break;

            case "d":
                for (int row = 0; row < boardSize; row++) {
                    int targetEmptyColIndex = boardSize - 1;
                    int lastMergedColIndex = -1;

                    for (int col = boardSize - 1; col >= 0; col--) {
                        if (board[row][col] != 0) {
                            int curNumber = board[row][col];
                            if (targetEmptyColIndex < boardSize - 1 && board[row][targetEmptyColIndex + 1] == curNumber && lastMergedColIndex != targetEmptyColIndex + 1) {
                                board[row][targetEmptyColIndex + 1] *= 2;
                                board[row][col] = 0;
                                lastMergedColIndex = targetEmptyColIndex + 1;
                                movedThisTime = true;
                            } else {
                                if (targetEmptyColIndex != col) {
                                    board[row][targetEmptyColIndex] = curNumber;
                                    board[row][col] = 0;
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
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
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
                .anyMatch(number -> number == gameLevel.getTargetNumber());
    }

    public int getNumberIn(int i, int j) {
        return board[i][j];
    }
    public int getSize(){
        return board.length;
    }
}
