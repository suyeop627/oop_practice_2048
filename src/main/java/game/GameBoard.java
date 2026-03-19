package game;

import game.gamelevel.GameLevel;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;

import java.util.List;

public class GameBoard {
    public final TilePositionStrategy tilePositionStrategy;
    public final TileNumberStrategy tileNumberStrategy;

    private TileGrid tileGrid;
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
        tileGrid = new TileGrid(size);
    }

    public void applyUserActionOnBoard(Direction direction) {
        moveTilesTo(direction);

        if (movedThisTime && tileGrid.hasEmptyTile()) {
            spawnNewTiles(1);
        }
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        Tile target = Tile.of(gameLevel.getTargetNumber());
        return tileGrid.contains(target);
    }

    public boolean isMoveUnavailable() {
        int size = getSize();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                TilePosition position = TilePosition.of(row, col);
                if (canMoveOrMergeFrom(position)) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getValueAt(int row, int col) {
        Tile tile = tileGrid.getTileAt(row, col);
        return tile.getValue();
    }

    public int getSize() {
        return tileGrid.getSize();
    }

    public boolean isMovedThisTime() {
        return movedThisTime;
    }

    private void moveTilesTo(Direction direction) {
        movedThisTime = false;
        int size = tileGrid.getSize();

        for (int lineIndex = 0; lineIndex < size; lineIndex++) {
            Line originalLine = tileGrid.extractLine(lineIndex, direction);
            Line mergedLine = originalLine.merge();

            if (!originalLine.equals(mergedLine)) {
                movedThisTime = true;
            }

            tileGrid.insertLine(lineIndex, direction, mergedLine);
        }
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

    private boolean canMoveOrMergeFrom(TilePosition position) {
        Tile tile = tileGrid.getTileAt(position);
        return tile.isEmpty()
                || canMergeDown(tile, position)
                || canMergeRight(tile, position);
    }

    private boolean canMergeDown(Tile tile, TilePosition position) {
        TilePosition downPosition = position.getDown();
        if(tileGrid.isInvalid(downPosition)){
            return false;
        }
        Tile downTile = tileGrid.getTileAt(downPosition);
        return tile.hasSameValueWith(downTile);
    }

    private boolean canMergeRight(Tile tile, TilePosition position) {
        TilePosition rightPosition = position.getRight();
        if(tileGrid.isInvalid(rightPosition)){
            return false;
        }
        Tile rightTile = tileGrid.getTileAt(rightPosition);
        return tile.hasSameValueWith(rightTile);
    }
}