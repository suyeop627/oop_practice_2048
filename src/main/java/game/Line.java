package game;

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

    public Tile[] getTiles() {
        return Arrays.copyOf(tiles, tiles.length);
    }

    public Line merge() {
        int size = tiles.length;
        Tile[] result = new Tile[size];
        for (int i = 0; i < size; i++) {
            result[i] = Tile.empty();
        }

        int targetEmptyIndex = 0;
        int lastMergedIndex = -1;

        for (Tile current : this.tiles) {
            if (!current.isEmpty()) {
                if (targetEmptyIndex > 0
                        && result[targetEmptyIndex - 1].hasSameValueWith(current)
                        && lastMergedIndex != targetEmptyIndex - 1) {

                    result[targetEmptyIndex - 1] = result[targetEmptyIndex - 1].merge(current);
                    lastMergedIndex = targetEmptyIndex - 1;
                } else {
                    result[targetEmptyIndex] = current;
                    targetEmptyIndex++;
                }
            }
        }
        return new Line(result);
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