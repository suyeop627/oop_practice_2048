package game;

public class LineMerger {
    private LineMerger() {
    }

    public static Tile[] merge(Tile[] line) {
        int size = line.length;
        Tile[] result = new Tile[size];

        for (int i = 0; i < size; i++) {
            result[i] = Tile.empty();
        }

        int targetEmptyIndex = 0;
        int lastMergedIndex = -1;

        for (Tile current : line) {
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
        return result;
    }
}