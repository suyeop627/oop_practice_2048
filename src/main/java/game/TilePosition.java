package game;

public class TilePosition {
    private final int rowIndex;
    private final int colIndex;

    private TilePosition(int rowIndex, int colIndex) {
        this.rowIndex = rowIndex;
        this.colIndex = colIndex;
    }

    public static TilePosition of(int rowIndex, int colIndex) {
        if (rowIndex < 0 || colIndex < 0) {
            throw new IllegalArgumentException("Tile의 좌표는 0 이상이어야 합니다.");
        }
        return new TilePosition(rowIndex, colIndex);
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public int getColIndex() {
        return colIndex;
    }
}
