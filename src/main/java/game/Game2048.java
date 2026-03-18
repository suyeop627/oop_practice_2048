package game;

import game.exception.GameException;
import game.io.InputHandler;
import game.io.OutputHandler;

import java.util.*;
import java.util.stream.IntStream;

public class Game2048 {
    private final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private final int[][] board = new int[4][4];

    private int gameStatus = 0; //0진행중, 1 성공, -1 실패
    private int targetNumber = -1;
    private int moveCount = 0;

    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;

    public Game2048(InputHandler inputHandler, OutputHandler outputHandler) {
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
    }

    public void run() {
        outputHandler.showGameStartMessage();
        targetNumber = getTargetNumber();
        assignInitialTile();

        while (true) {
            try {
                outputHandler.showGameStatus(board, moveCount);

                String directionToMoveTile = inputHandler.getUserActionForMovingTiles();
                boolean isTileMoved = moveAndMergeTiles(directionToMoveTile);

                List<int[]> emptyTilePoints = extractEmptyTilePoints();

                updateGameStatus(emptyTilePoints);

                if (gameStatus == 1) {
                    outputHandler.showGameCompletedMessage(targetNumber);
                    return;
                }
                if (gameStatus == -1) {
                    outputHandler.showGameFailedMessage(targetNumber);
                    return;
                }
                if (isTileMoved) {
                    moveCount++;
                    assignNewNumberTile(emptyTilePoints);
                }
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    private int getTargetNumber() {
        while (targetNumber < 0) {
            try {
                outputHandler.showGameLevel();
                targetNumber = inputHandler.getTargetNumberFromUser();
            } catch (GameException e) {
                outputHandler.showSimpleMessage(e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return targetNumber;
    }


    private boolean moveAndMergeTiles(String direction) {
        boolean isTileMoved = false;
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
                                isTileMoved = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    board[targetEmptyRowIndex][j] = curNumber;
                                    board[i][j] = 0;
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
                        if (board[i][j] != 0) {
                            int curNumber = board[i][j];
                            if (targetEmptyRowIndex < 3 && board[targetEmptyRowIndex + 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex + 1) {
                                board[targetEmptyRowIndex + 1][j] *= 2;
                                board[i][j] = 0;
                                lastMergedRowIndex = targetEmptyRowIndex + 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyRowIndex != i) {
                                    board[targetEmptyRowIndex][j] = curNumber;
                                    board[i][j] = 0;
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
                        if (board[i][j] != 0) {
                            int curNumber = board[i][j];
                            if (targetEmptyColIndex > 0 && board[i][targetEmptyColIndex - 1] == curNumber && lastMergedColIndex != targetEmptyColIndex - 1) {
                                board[i][targetEmptyColIndex - 1] *= 2;
                                board[i][j] = 0;
                                lastMergedColIndex = targetEmptyColIndex - 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    board[i][targetEmptyColIndex] = curNumber;
                                    board[i][j] = 0;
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
                        if (board[i][j] != 0) {
                            int curNumber = board[i][j];
                            if (targetEmptyColIndex < 3 && board[i][targetEmptyColIndex + 1] == curNumber && lastMergedColIndex != targetEmptyColIndex + 1) {
                                board[i][targetEmptyColIndex + 1] *= 2;
                                board[i][j] = 0;
                                lastMergedColIndex = targetEmptyColIndex + 1;
                                isTileMoved = true;
                            } else {
                                if (targetEmptyColIndex != j) {
                                    board[i][targetEmptyColIndex] = curNumber;
                                    board[i][j] = 0;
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

    private List<int[]> extractEmptyTilePoints() {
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

    private void assignNewNumberTile(List<int[]> emptyList) {
        Collections.shuffle(emptyList);
        int[] newNumberPosition = emptyList.getFirst();
        board[newNumberPosition[0]][newNumberPosition[1]] = 2;
    }

    private boolean isMergeableTilesNotExist() {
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

    private void updateGameStatus(List<int[]> emptyTilePoints) {
        if (isTargetNumberMade()) {
            gameStatus = 1;
        }

        if (emptyTilePoints.isEmpty() && isMergeableTilesNotExist()) {
            gameStatus = -1;
        }
    }

    private boolean isTargetNumberMade() {
        return Arrays.stream(board)
                .flatMapToInt(IntStream::of)
                .anyMatch(number -> number == targetNumber);
    }

    private void assignInitialTile() {
        Random random = new Random();
        int assignedTimeCount = 0;
        do {
            int row = random.nextInt(4);
            int col = random.nextInt(4);
            if (board[row][col] == 0) {
                board[row][col] = 2;
                assignedTimeCount++;
            }
        } while (assignedTimeCount < 2);
    }
}
