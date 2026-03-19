package game;

import game.gamelevel.GameLevel;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameBoard {
    public final TilePositionStrategy tilePositionStrategy;
    public final TileNumberStrategy tileNumberStrategy;

    private Tile[][] board;
    private boolean movedThisTime = false;
    private GameStatus gameStatus;

    public GameBoard(TilePositionStrategy tilePositionStrategy,
                     TileNumberStrategy tileNumberStrategy) {
        this.tilePositionStrategy = tilePositionStrategy;
        this.tileNumberStrategy = tileNumberStrategy;
    }

    public void initializeGame(GameLevel gameLevel) {
        gameStatus = GameStatus.IN_PROGRESS;
        generateInitialBoard(gameLevel);

        assignNewNumberTile(extractEmptyTilePositions());
        assignNewNumberTile(extractEmptyTilePositions());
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

    public void applyUserActionOnBoard(Direction direction, GameLevel gameLevel) {
        moveTilesTo(direction);

        List<TilePosition> emptyTilePoints = extractEmptyTilePositions();
        updateGameStatus(emptyTilePoints, gameLevel);

        if (movedThisTime && !emptyTilePoints.isEmpty()) {
            assignNewNumberTile(emptyTilePoints);
        }
    }

    private void moveTilesTo(Direction direction) {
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

    private List<TilePosition> extractEmptyTilePositions() {
        List<TilePosition> emptyTilePoints = new ArrayList<>();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
                if (board[row][col].isEmpty()) {
                    emptyTilePoints.add(TilePosition.of(row, col));
                }
            }
        }
        return emptyTilePoints;
    }

    public boolean isMovedThisTime() {
        return movedThisTime;
    }

    private void assignNewNumberTile(List<TilePosition> emptyList) {
        TilePosition tilePosition = tilePositionStrategy.selectPosition(emptyList);
        int newNumber = tileNumberStrategy.generateNumber();
        board[tilePosition.getRowIndex()][tilePosition.getColIndex()] = Tile.of(newNumber);
    }

    private boolean isMergeableTilesNotExist() {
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

    private boolean isTargetNumberMade(GameLevel gameLevel) {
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

    private void updateGameStatus(List<TilePosition> emptyTilePoints, GameLevel gameLevel) {
        if (isTargetNumberMade(gameLevel)) {
            gameStatus = GameStatus.COMPLETED;
        } else if (emptyTilePoints.isEmpty() && isMergeableTilesNotExist()) {
            gameStatus = GameStatus.FAILED;
        }
    }
}