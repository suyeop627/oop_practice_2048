package game.board.component;

import java.util.Objects;

public class Tile {
    private static final int EMPTY_VALUE = 0;
    private final int value;

    private Tile(int value) {
        this.value = value;
    }

    public static Tile empty() {
        return new Tile(EMPTY_VALUE);
    }

    public static Tile of(int value) {
        return new Tile(value);
    }

    public Tile merge(Tile other) {
        if (!this.hasSameValueWith(other)) {
            throw new IllegalArgumentException("서로 다른 타일은 병합할 수 없습니다.");
        }
        return new Tile(this.value + other.value);
    }

    public boolean hasSameValueWith(Tile other) {
        if (this.isEmpty() || other.isEmpty()) {
            return false;
        }
        return this.value == other.value;
    }

    public boolean isEmpty() {
        return this.value == EMPTY_VALUE;
    }

    public int getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tile tile)) return false;
        return value == tile.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}