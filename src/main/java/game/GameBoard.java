package game;

import game.gamelevel.GameLevel;

import java.util.*;
import java.util.stream.IntStream;

public class GameBoard {
    public static final Random RANDOM = new Random();
    private int[][] board;

    private final int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private boolean movedThisTime = false;

    private GameStatus gameStatus;

    public void initializeGame(GameLevel gameLevel) {
        gameStatus = GameStatus.IN_PROGRESS;
        int size = gameLevel.getLengthOfSide();
        board = new int[size][size];

        assignInitialTile(gameLevel);
    }

    private void assignInitialTile(GameLevel gameLevel) {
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

    public void moveAndMergeTiles(String direction, GameLevel gameLevel) {
        movedThisTime = false;
        int size = board.length;

        for (int index = 0; index < size; index++) {
            int[] originalLine = extractLine(index, direction, size);
            int[] mergedLine = LineMerger.merge(originalLine);

            if (!Arrays.equals(originalLine, mergedLine)) {
                movedThisTime = true;
            }

            insertLine(index, direction, mergedLine, size);
        }
        List<int[]> emptyTilePoints = extractEmptyTilePoints();
        updateGameStatus(emptyTilePoints, gameLevel);

        if (movedThisTime) {
            assignNewNumberTile(emptyTilePoints);
        }
    }

    private int[] extractLine(int index, String direction, int size) {
        int[] line = new int[size];
        for (int j = 0; j < size; j++) {
            switch (direction) {
                case "w" -> line[j] = board[j][index];
                case "s" -> line[j] = board[size - 1 - j][index];
                case "a" -> line[j] = board[index][j];
                case "d" -> line[j] = board[index][size - 1 - j];
            }
        }
        return line;
    }

    private void insertLine(int index, String direction, int[] line, int size) {
        for (int j = 0; j < size; j++) {
            switch (direction) {
                case "w" -> board[j][index] = line[j];
                case "s" -> board[size - 1 - j][index] = line[j];
                case "a" -> board[index][j] = line[j];
                case "d" -> board[index][size - 1 - j] = line[j];
            }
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
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
                if (canMergeWithAdjacent(row, col, board)) {
                    return false;
                }
            }
        }
        return true;
    }


    private boolean canMergeWithAdjacent(int i, int j, int[][] board) {
        boolean isMergeable = false;
        for (int[] direction : directions) {
            int nx = i + direction[0];
            int ny = j + direction[1];
            if (nx >= 0 && nx < board.length && ny >= 0 && ny < board.length && board[nx][ny] == board[i][j]) {
                    isMergeable = true;
                    break;
                }

        }
        return isMergeable;
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        return Arrays.stream(board)
                .flatMapToInt(IntStream::of)
                .anyMatch(number -> number == gameLevel.getTargetNumber());
    }

    public int getNumberIn(int i, int j) {
        return board[i][j];
    }

    public int getSize() {
        return board.length;
    }

    public boolean isInProgress() {
        return gameStatus == GameStatus.IN_PROGRESS;
    }

    public boolean isCompleted() {
        return gameStatus == GameStatus.COMPLETED;
    }

    public boolean isFailed() {
        return gameStatus == GameStatus.FAILED;
    }


    private void updateGameStatus(List<int[]> emptyTilePoints, GameLevel gameLevel) {
        if (isTargetNumberMade(gameLevel)) {
            gameStatus = GameStatus.COMPLETED;
        }

        if (emptyTilePoints.isEmpty() && isMergeableTilesNotExist()) {
            gameStatus = GameStatus.FAILED;
        }
    }
}
