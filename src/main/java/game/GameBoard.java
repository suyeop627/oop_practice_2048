package game;

import game.gamelevel.GameLevel;

import java.util.*;

public class GameBoard {
    public static final Random RANDOM = new Random();

    private Tile[][] board;
    private boolean movedThisTime = false;
    private GameStatus gameStatus;

    public void initializeGame(GameLevel gameLevel) {
        gameStatus = GameStatus.IN_PROGRESS;
        generateInitialBoard(gameLevel);
        assignInitialTile(gameLevel);
    }

    private void generateInitialBoard(GameLevel gameLevel) {
        int size = gameLevel.getLengthOfSide();
        board = new Tile[size][size];

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                board[row][col] = Tile.empty();
            }
        }
    }

    private void assignInitialTile(GameLevel gameLevel) {
        int assignedTimeCount = 0;
        do {
            int row = RANDOM.nextInt(gameLevel.getLengthOfSide());
            int col = RANDOM.nextInt(gameLevel.getLengthOfSide());
            if (board[row][col].isEmpty()) {
                board[row][col] = Tile.of(2);
                assignedTimeCount++;
            }
        } while (assignedTimeCount < 2);
    }

    public void moveAndMergeTiles(Direction direction, GameLevel gameLevel) {
        movedThisTime = false;
        int size = board.length;

        for (int index = 0; index < size; index++) {
            Tile[] originalLine = extractLine(index, direction, size);
            Tile[] mergedLine = LineMerger.merge(originalLine);

            if (!Arrays.equals(originalLine, mergedLine)) {
                movedThisTime = true;
            }

            insertLine(index, direction, mergedLine, size);
        }

        List<int[]> emptyTilePoints = extractEmptyTilePoints();
        updateGameStatus(emptyTilePoints, gameLevel);

        if (movedThisTime && !emptyTilePoints.isEmpty()) {
            assignNewNumberTile(emptyTilePoints);
        }
    }

    private Tile[] extractLine(int index, Direction direction, int size) {
        Tile[] line = new Tile[size];
        for (int j = 0; j < size; j++) {
            switch (direction) {
                case UP -> line[j] = board[j][index];
                case DOWN -> line[j] = board[size - 1 - j][index];
                case LEFT -> line[j] = board[index][j];
                case RIGHT -> line[j] = board[index][size - 1 - j];
            }
        }
        return line;
    }

    private void insertLine(int index, Direction direction, Tile[] line, int size) {
        for (int j = 0; j < size; j++) {
            switch (direction) {
                case UP -> board[j][index] = line[j];
                case DOWN -> board[size - 1 - j][index] = line[j];
                case LEFT -> board[index][j] = line[j];
                case RIGHT -> board[index][size - 1 - j] = line[j];
            }
        }
    }

    public List<int[]> extractEmptyTilePoints() {
        List<int[]> emptyTilePoints = new ArrayList<>();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
                if (board[row][col].isEmpty()) {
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
        board[newNumberPosition[0]][newNumberPosition[1]] = Tile.of(2);
    }

    public boolean isMergeableTilesNotExist() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
                if (canMergeWithAdjacent(row, col)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean canMergeWithAdjacent(int rowIndex, int colIndex) {
        Tile currentTile = board[rowIndex][colIndex];
        if (currentTile.isEmpty()) {
            return false;
        }

        for (Direction direction : Direction.values()) {
            int nextRow = rowIndex + direction.getRowDelta();
            int nextCol = colIndex + direction.getColDelta();

            if (nextRow >= 0 && nextRow < board.length && nextCol >= 0 && nextCol < board.length) {
                Tile nextTile = board[nextRow][nextCol];
                if (currentTile.hasSameValueWith(nextTile)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        return Arrays.stream(board)
                .flatMap(Arrays::stream)
                .anyMatch(tile -> tile.getValue() == gameLevel.getTargetNumber());
    }

    public int getValueAt(int row, int col) {
        return board[row][col].getValue();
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
        } else if (emptyTilePoints.isEmpty() && isMergeableTilesNotExist()) {
            gameStatus = GameStatus.FAILED;
        }
    }
}