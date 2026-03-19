package game;

import game.exception.GameException;

public enum Direction {
    UP(-1, 0),
    DOWN(1, 0),
    LEFT(0, -1),
    RIGHT(0, 1),
    ;

    private final int rowDelta;
    private final int colDelta;

    Direction(int rowDelta, int colDelta) {
        this.rowDelta = rowDelta;
        this.colDelta = colDelta;
    }

    public static Direction from(String command) {
        return switch (command) {
            case "w", "W" -> UP;
            case "s", "S" -> DOWN;
            case "a", "A" -> LEFT;
            case "d", "D" -> RIGHT;
            default -> throw new GameException("잘못된 방향을 입력했습니다. w(상),s(하),d(좌),a(우) 로 방향을 입력해주세요.");
        };
    }

    public int getRowDelta() {
        return rowDelta;
    }

    public int getColDelta() {
        return colDelta;
    }
}
