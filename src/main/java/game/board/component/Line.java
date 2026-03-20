package game.board.component;

import java.util.Arrays;
import java.util.Objects;

public class Line {
    private final Tile[] tiles;

    private Line(Tile[] tiles) {
        this.tiles = Arrays.copyOf(tiles, tiles.length);
    }

    public static Line from(Tile[] tiles) {
        return new Line(tiles);
    }

    public Line merge() {
        Tile[] resultTiles = new Tile[tiles.length];
        Arrays.fill(resultTiles, Tile.empty());

        int currentResultTilesIndex = 0;
        int lastMergedIndex = -1;

        for (Tile current : this.tiles) {
            if (current.isEmpty()) {
                continue;
            }
            int prevResultTilesIndex = currentResultTilesIndex - 1;

            boolean canMerge = prevResultTilesIndex >= 0
                    && resultTiles[prevResultTilesIndex].hasSameValueWith(current)
                    && lastMergedIndex != prevResultTilesIndex;

            if (canMerge) {
                resultTiles[prevResultTilesIndex] = resultTiles[prevResultTilesIndex].merge(current);
                lastMergedIndex = prevResultTilesIndex;
            } else {
                resultTiles[currentResultTilesIndex] = current;
                currentResultTilesIndex++;
            }
        }
        return from(resultTiles);
    }

    public Tile[] getTiles() {
        return Arrays.copyOf(tiles, tiles.length);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Line line)) return false;
        return Objects.deepEquals(tiles, line.tiles);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(tiles);
    }
}