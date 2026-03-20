package game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TileGrid {
    private final Tile[][] grid;

    public TileGrid(int size) {
        this.grid = new Tile[size][size];
        Arrays.stream(grid)
                .forEach(tiles -> Arrays.fill(tiles, Tile.empty()));
    }

    public Line extractLine(int lineIndex, Direction direction) {
        int size = getSize();

        Tile[] tiles = new Tile[size];
        for (int i = 0; i < size; i++) {
            TilePosition position = direction.getBoardPosition(lineIndex, i, size);
            tiles[i] = getTileAt(position);
        }
        return Line.from(tiles);
    }

    public void insertLine(int lineIndex, Direction direction, Line line) {
        int size = getSize();
        Tile[] tiles = line.getTiles();
        for (int i = 0; i < size; i++) {
            TilePosition position = direction.getBoardPosition(lineIndex, i, size);
            setTileAt(tiles[i], position);
        }
    }

    public boolean hasEmptyTile() {
        return Arrays.stream(grid)
                .flatMap(Arrays::stream)
                .anyMatch(Tile::isEmpty);
    }

    public boolean contains(Tile target) {
        return Arrays.stream(grid)
                .flatMap(Arrays::stream)
                .anyMatch(tile -> tile.hasSameValueWith(target));
    }

    public boolean isInvalid(TilePosition position) {
        int rowIndex = position.getRowIndex();
        int colIndex = position.getColIndex();

        return rowIndex < 0 || rowIndex >= grid.length
                || colIndex < 0 || colIndex >= grid.length;
    }

    public List<TilePosition> extractEmptyTilePositions() {
        List<TilePosition> emptyTilePoints = new ArrayList<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid.length; col++) {
                if (grid[row][col].isEmpty()) {
                    emptyTilePoints.add(TilePosition.of(row, col));
                }
            }
        }
        return emptyTilePoints;
    }

    public boolean hasEmptyOrSameAdjacentValue() {
        int size = getSize();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                TilePosition position = TilePosition.of(row, col);
                Tile tile = getTileAt(position);
                if (tile.isEmpty() || hasSameAdjacentValue(tile, position)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setTileAt(Tile tile, TilePosition tilePosition) {
        grid[tilePosition.getRowIndex()][tilePosition.getColIndex()] = tile;
    }

    public Tile getTileAt(int row, int col) {
        return grid[row][col];
    }

    public Tile getTileAt(TilePosition position) {
        return grid[position.getRowIndex()][position.getColIndex()];
    }

    public int getSize() {
        return grid.length;
    }

    private boolean hasSameAdjacentValue(Tile tile, TilePosition position) {
        return isSameWithDown(tile, position) || isSameWithRight(tile, position);
    }

    private boolean isSameWithDown(Tile tile, TilePosition position) {
        TilePosition downPosition = position.getDown();
        if (isInvalid(downPosition)) {
            return false;
        }
        Tile downTile = getTileAt(downPosition);
        return tile.hasSameValueWith(downTile);
    }

    private boolean isSameWithRight(Tile tile, TilePosition position) {
        TilePosition rightPosition = position.getRight();
        if (isInvalid(rightPosition)) {
            return false;
        }
        Tile rightTile = getTileAt(rightPosition);
        return tile.hasSameValueWith(rightTile);
    }

}
