package game.board;

import game.board.component.Line;
import game.board.component.Tile;
import game.board.component.TilePosition;
import game.board.strategy.TileNumberGenerator;
import game.board.strategy.TilePositionSelector;
import game.direction.MoveDirection;
import game.level.GameLevel;

import java.util.ArrayList;
import java.util.List;

public class GameBoardManager {
    private final TilePositionSelector tilePositionSelector;
    private final TileNumberGenerator tileNumberGenerator;

    private GameBoard gameBoard;

    public GameBoardManager(TilePositionSelector tilePositionSelector,
                            TileNumberGenerator tileNumberGenerator) {
        this.tilePositionSelector = tilePositionSelector;
        this.tileNumberGenerator = tileNumberGenerator;
    }

    public void initializeGame(GameLevel gameLevel) {
        createInitialBoard(gameLevel);
        spawnNewTiles(2);
    }

    public boolean applyOnGameBoard(MoveDirection moveDirection) {
        boolean isMoved = moveTilesTo(moveDirection);

        if (isMoved && gameBoard.hasEmptyTile()) {
            spawnNewTiles(1);
        }
        return isMoved;
    }

    public boolean isTargetNumberMade(GameLevel gameLevel) {
        Tile target = Tile.of(gameLevel.getTargetNumber());
        return gameBoard.contains(target);
    }

    public boolean isMoveUnavailable() {
        return !gameBoard.hasEmptyOrSameAdjacentValue();
    }

    public int getValueAt(int row, int col) {
        Tile tile = gameBoard.getTileAt(row, col);
        return tile.getValue();
    }

    public int getGameBoardSize() {
        return gameBoard.getSize();
    }

    private void createInitialBoard(GameLevel gameLevel) {
        int size = gameLevel.getLengthOfSide();
        gameBoard = new GameBoard(size);
    }

    private void spawnNewTiles(int count) {
        List<TilePosition> emptyTilePositions = gameBoard.extractEmptyTilePositions();
        if (emptyTilePositions.isEmpty()) {
            return;
        }

        ArrayList<TilePosition> mutableTilePositions = new ArrayList<>(emptyTilePositions);
        placeNewTileOnEmptyPosition(count, mutableTilePositions);
    }

    private void placeNewTileOnEmptyPosition(int count, List<TilePosition> emptyTilePositions) {
        for (int i = 0; i < count; i++) {
            TilePosition tilePosition = tilePositionSelector.selectPosition(emptyTilePositions);
            Tile tile = Tile.of(tileNumberGenerator.generateNumber());

            gameBoard.setTileAt(tile, tilePosition);
            emptyTilePositions.remove(tilePosition);
        }
    }

    private boolean moveTilesTo(MoveDirection moveDirection) {
        boolean isMoved = false;
        int size = gameBoard.getSize();

        for (int lineIndex = 0; lineIndex < size; lineIndex++) {
            Line originalLine = gameBoard.extractLine(lineIndex, moveDirection);
            Line mergedLine = originalLine.merge();

            if (!originalLine.equals(mergedLine)) {
                isMoved = true;
            }

            gameBoard.insertLine(mergedLine, lineIndex, moveDirection);
        }
        return isMoved;
    }
}