package game;

import game.gamelevel.GameLevel;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

import java.util.List;

public class GameBoard {
    private final TilePositionStrategy tilePositionStrategy;
    private final TileNumberStrategy tileNumberStrategy;

    private TileGrid tileGrid;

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
        tileGrid = new TileGrid(size);
    }

    public boolean applyUserActionOnBoard(Direction direction) {
        boolean isMoved = moveTilesTo(direction);

        if (isMoved && tileGrid.hasEmptyTile()) {
            spawnNewTiles(1);
        }
        return isMoved;
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        Tile target = Tile.of(gameLevel.getTargetNumber());
        return tileGrid.contains(target);
    }

    public boolean isMoveUnavailable() {
        return !tileGrid.hasEmptyOrSameAdjacentValue();
    }

    public int getValueAt(int row, int col) {
        Tile tile = tileGrid.getTileAt(row, col);
        return tile.getValue();
    }

    public int getSize() {
        return tileGrid.getSize();
    }

    private boolean moveTilesTo(Direction direction) {
        boolean movedAnyTile = false;
        int size = tileGrid.getSize();

        for (int lineIndex = 0; lineIndex < size; lineIndex++) {
            Line originalLine = tileGrid.extractLine(lineIndex, direction);
            Line mergedLine = originalLine.merge();

            if (!originalLine.equals(mergedLine)) {
                movedAnyTile = true;
            }

            tileGrid.insertLine(lineIndex, direction, mergedLine);
        }
        return movedAnyTile;
    }

    private void spawnNewTiles(int count) {
        List<TilePosition> emptyTilePositions = tileGrid.extractEmptyTilePositions();
        if (emptyTilePositions.isEmpty()) {
            return;
        }

        for (int i = 0; i < count; i++) {
            TilePosition tilePosition = tilePositionStrategy.selectPosition(emptyTilePositions);
            Tile tile = Tile.of(tileNumberStrategy.generateNumber());

            tileGrid.setTileAt(tile, tilePosition);
            emptyTilePositions.remove(tilePosition);
        }
    }
}