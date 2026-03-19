package game.random;

import game.TilePosition;

import java.util.List;

public interface TilePositionStrategy {
    TilePosition selectPosition(List<TilePosition> tilePositions);
}
