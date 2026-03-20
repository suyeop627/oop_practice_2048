package game.board.component;

import java.util.Objects;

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

    public TilePosition getRight() {
        return of(rowIndex, colIndex + 1);
    }

    public TilePosition getDown() {
        return of(rowIndex + 1, colIndex);
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public int getColIndex() {
        return colIndex;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TilePosition that)) return false;
        return getRowIndex() == that.getRowIndex() && getColIndex() == that.getColIndex();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRowIndex(), getColIndex());
    }
}
