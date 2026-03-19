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

    public GameBoard(TilePositionStrategy tilePositionStrategy,
                     TileNumberStrategy tileNumberStrategy) {
        this.tilePositionStrategy = tilePositionStrategy;
        this.tileNumberStrategy = tileNumberStrategy;
    }

    public void initializeGameBoard(GameLevel gameLevel) {
        generateInitialBoard(gameLevel);
        spawnNewTiles(2);
    }

    private void generateInitialBoard(GameLevel gameLevel) {
        int size = gameLevel.getLengthOfSide();
        board = new Tile[size][size];

        Arrays.stream(board)
                .forEach(tiles -> Arrays.fill(tiles, Tile.empty()));
    }

    public void applyUserActionOnBoard(Direction direction) {
        moveTilesTo(direction);

        List<TilePosition> emptyTilePoints = extractEmptyTilePositions();

        if (movedThisTime && !emptyTilePoints.isEmpty()) {
            spawnNewTiles(1);
        }
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        return Arrays.stream(board)
                .flatMap(Arrays::stream)
                .anyMatch(tile ->
                        tile.getValue() == gameLevel.getTargetNumber()
                );
    }

    public boolean isMoveUnavailable() {
        int size = getSize();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (canMoveAt(row, col)) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getValueAt(int row, int col) {
        return board[row][col].getValue();
    }

    public int getSize() {
        return board.length;
    }

    public boolean isMovedThisTime() {
        return movedThisTime;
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
    private Tile[] extractLine(int lineIndex, Direction direction, int boardSize) {
        Tile[] line = new Tile[boardSize];
        for (int i = 0; i < boardSize; i++) {
            TilePosition position = direction.getBoardPosition(lineIndex, i, boardSize);
            line[i] = board[position.getRowIndex()][position.getColIndex()];
        }
        return line;
    }

    private void insertLine(int lineIndex, Direction direction, Tile[] line, int boardSize) {
        for (int i = 0; i < boardSize; i++) {
            TilePosition pos = direction.getBoardPosition(lineIndex, i, boardSize);
            board[pos.getRowIndex()][pos.getColIndex()] = line[i];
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


    private void spawnNewTiles(int count) {
        List<TilePosition> emptyTilePositions = extractEmptyTilePositions();
        if (emptyTilePositions.isEmpty()) {
            return;
        }
        for (int i = 0; i < count; i++) {
            TilePosition tilePosition = tilePositionStrategy.selectPosition(emptyTilePositions);
            int newNumber = tileNumberStrategy.generateNumber();

            board[tilePosition.getRowIndex()][tilePosition.getColIndex()] = Tile.of(newNumber);
            emptyTilePositions.remove(tilePosition);
        }
    }


    private boolean canMoveAt(int row, int col) {
        int currentValue = getValueAt(row, col);
        return isEmptyTile(currentValue)
                || canMergeDown(row, col, currentValue)
                || canMergeRight(row, col, currentValue);
    }

    private boolean isEmptyTile(int currentValue) {
        return currentValue == 0;
    }

    private boolean canMergeDown(int row, int col, int currentValue) {
        return row + 1 < getSize() && currentValue == getValueAt(row + 1, col);
    }

    private boolean canMergeRight(int row, int col, int currentValue) {
        return col + 1 < getSize() && currentValue == getValueAt(row, col + 1);
    }
}