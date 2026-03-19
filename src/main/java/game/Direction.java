package game;

import game.exception.GameException;

public enum Direction {
    UP {
        @Override
        public TilePosition getBoardPosition(int lineIndexInBoard, int indexInLine, int boardSize) {
            return TilePosition.of(indexInLine, lineIndexInBoard);
        }
    },
    DOWN {
        @Override
        public TilePosition getBoardPosition(int lineIndexInBoard, int indexInLine, int boardSize) {
            return TilePosition.of(boardSize - 1 - indexInLine, lineIndexInBoard);
        }
    },
    LEFT {
        @Override
        public TilePosition getBoardPosition(int lineIndexInBoard, int indexInLine, int boardSize) {
            return TilePosition.of(lineIndexInBoard, indexInLine);
        }
    },
    RIGHT {
        @Override
        public TilePosition getBoardPosition(int lineIndexInBoard, int indexInLine, int boardSize) {
            return TilePosition.of(lineIndexInBoard, boardSize - 1 - indexInLine);
        }
    };

    /**
     *
     * @param lineIndexInBoard: board에서 Direction 기준으로 몇번째 줄인지 (UP/DOWN: 보드의 colIndex, LEFT/RIGHT: 보드의 rowIndex)
     * @param indexInLine:      line안에서 몇번째 요소인지(0 ~ boardSize -1)
     * @param boardSize:        board 크기
     * @return TilePosition
     */
    public abstract TilePosition getBoardPosition(int lineIndexInBoard, int indexInLine, int boardSize);


    public static Direction from(String command) {
        return switch (command) {
            case "w", "W" -> UP;
            case "s", "S" -> DOWN;
            case "a", "A" -> LEFT;
            case "d", "D" -> RIGHT;
            default -> throw new GameException("잘못된 방향을 입력했습니다. w(상),s(하),a(좌),d(우) 로 방향을 입력해주세요.");
        };
    }
}
