package game.random;

import game.TilePosition;

import java.util.Collections;
import java.util.List;

public class RandomTilePositionStrategy implements TilePositionStrategy {

    @Override
    public TilePosition selectPosition(List<TilePosition> tilePositions) {
        Collections.shuffle(tilePositions);
        return tilePositions.getFirst();
    }
}
