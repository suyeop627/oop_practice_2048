package game.board;

import game.board.component.Line;
import game.board.component.Tile;
import game.board.component.TilePosition;
import game.direction.MoveDirection;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class GameBoard {
    private final Tile[][] grid;

    public GameBoard(int size) {
        this.grid = new Tile[size][size];
        Arrays.stream(grid)
                .forEach(tiles -> Arrays.fill(tiles, Tile.empty()));
    }

    public Line extractLine(int lineIndex, MoveDirection moveDirection) {
        int size = getSize();
        Tile[] tiles = new Tile[size];

        for (int i = 0; i < size; i++) {
            TilePosition position = moveDirection.toBoardPosition(lineIndex, i, size);
            tiles[i] = getTileAt(position);
        }
        return Line.from(tiles);
    }

    public void insertLine(Line line, int lineIndex, MoveDirection moveDirection) {
        int size = getSize();
        Tile[] tiles = line.getTiles();

        for (int i = 0; i < size; i++) {
            TilePosition position = moveDirection.toBoardPosition(lineIndex, i, size);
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
        return streamOfAllPositions()
                .filter(pos -> getTileAt(pos).isEmpty())
                .toList();
    }

    public boolean hasEmptyOrSameAdjacentValue() {
        return streamOfAllPositions()
                .anyMatch(position -> {
                    Tile tile = getTileAt(position);
                    return tile.isEmpty() || hasSameAdjacentValue(tile, position);
                });
    }

    public void setTileAt(Tile tile, TilePosition tilePosition) {
        grid[tilePosition.getRowIndex()][tilePosition.getColIndex()] = tile;
    }

    public Tile getTileAt(int row, int col) {
        return grid[row][col];
    }

    public Tile getTileAt(TilePosition position) {
        return getTileAt(position.getRowIndex(), position.getColIndex());
    }

    public int getSize() {
        return grid.length;
    }

    private Stream<TilePosition> streamOfAllPositions() {
        int size = getSize();
        return IntStream.range(0, size)
                .boxed()
                .flatMap(row ->
                        IntStream.range(0, size)
                                .mapToObj(col -> TilePosition.of(row, col))
                );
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
