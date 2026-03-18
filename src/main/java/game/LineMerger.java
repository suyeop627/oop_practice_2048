package game;

public class LineMerger {
    private LineMerger() {
    }

    public static int[] merge(int[] line) {
        int size = line.length;
        int[] result = new int[size];
        int targetEmptyIndex = 0;
        int lastMergedIndex = -1;

        for (int i = 0; i < size; i++) {
            if (line[i] != 0) {
                if (targetEmptyIndex > 0 && result[targetEmptyIndex - 1] == line[i] && lastMergedIndex != targetEmptyIndex - 1) {
                    result[targetEmptyIndex - 1] *= 2;
                    lastMergedIndex = targetEmptyIndex - 1;
                } else {
                    result[targetEmptyIndex] = line[i];
                    targetEmptyIndex++;
                }
            }
        }
        return result;
    }
}