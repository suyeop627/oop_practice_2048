package game.board.strategy;

import game.board.component.TilePosition;

import java.util.Collections;
import java.util.List;

public class RandomTilePositionSelector implements TilePositionSelector {

    @Override
    public TilePosition selectPosition(List<TilePosition> tilePositions) {
        Collections.shuffle(tilePositions);
        return tilePositions.getFirst();
    }
}
