package game.board.strategy;

import game.board.component.TilePosition;

import java.util.List;

public interface TilePositionSelector {
    TilePosition selectPosition(List<TilePosition> tilePositions);
}
