package game.board;

import game.board.component.Line;
import game.board.component.Tile;
import game.board.component.TilePosition;
import game.direction.MoveDirection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GameBoardTest {

    @DisplayName("TileGrid 초기화 시, value가 0인 Tile로 이뤄진 이차원 배열이 생성된다.")
    @Test
    void initializeGameBoardTest() {
        // given
        int size = 3;

        // when
        GameBoard gameBoard = new GameBoard(3);

        // then
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                assertThat(gameBoard.getTileAt(i, j).isEmpty()).isTrue();
            }
        }

    }

    @DisplayName("주어진 TilePosition이 TileGrid 안의 유효하지 않은 값인지 확인한다.")
    @Test
    void isInvalidTest() {
        // given
        GameBoard gameBoard = new GameBoard(3);
        TilePosition validPosition1 = TilePosition.of(0, 0);
        TilePosition validPosition2 = TilePosition.of(2, 2);
        TilePosition invalidPosition = TilePosition.of(3, 3);
        // when
        boolean validResult1 = gameBoard.isInvalid(validPosition1);
        boolean validResult2 = gameBoard.isInvalid(validPosition2);
        boolean invalidResult = gameBoard.isInvalid(invalidPosition);

        // then
        assertThat(validResult1).isFalse();
        assertThat(validResult2).isFalse();
        assertThat(invalidResult).isTrue();

    }

    @DisplayName("TileGrid 안에 비어있는 타일의 위치를 반환한다.")
    @Test
    void extractEmptyTilePositionsTest() {
        // given
        GameBoard gameBoard = new GameBoard(2);
        gameBoard.setTileAt(Tile.of(2), TilePosition.of(0, 0));
        gameBoard.setTileAt(Tile.of(2), TilePosition.of(1, 1));

        // when
        List<TilePosition> emptyTilePositions = gameBoard.extractEmptyTilePositions();

        // then
        assertThat(emptyTilePositions).hasSize(2)
                .containsExactlyInAnyOrder(
                        TilePosition.of(1, 0),
                        TilePosition.of(0, 1)
                );
    }


    @Nested
    @DisplayName("extractLine")
    class ExtractLine {
        @DisplayName("지정된 행의 왼쪽에서부터 오른쪽으로 Line을 추출한다.")
        @Test
        void extractLine_left() {
            // given
            int rowIndex = 0;
            int tileGridSize = 3;

            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(8), TilePosition.of(rowIndex, 0));
            gameBoard.setTileAt(Tile.of(4), TilePosition.of(rowIndex, 1));
            gameBoard.setTileAt(Tile.of(2), TilePosition.of(rowIndex, 2));

            MoveDirection moveDirection = MoveDirection.LEFT;

            // when
            Line line = gameBoard.extractLine(rowIndex, moveDirection);

            // then
            Tile[] tiles = line.getTiles();

            assertThat(tiles).hasSize(tileGridSize);
            assertThat(tiles[0]).isEqualTo(Tile.of(8));
            assertThat(tiles[1]).isEqualTo(Tile.of(4));
            assertThat(tiles[2]).isEqualTo(Tile.of(2));
        }

        @DisplayName("지정된 행의 오른쪽에서부터 왼쪽 방향으로 Line을 추출한다.")
        @Test
        void extractLine_right() {
            // given
            int rowIndex = 0;
            int tileGridSize = 3;

            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(8), TilePosition.of(rowIndex, 0));
            gameBoard.setTileAt(Tile.of(4), TilePosition.of(rowIndex, 1));
            gameBoard.setTileAt(Tile.of(2), TilePosition.of(rowIndex, 2));

            MoveDirection moveDirection = MoveDirection.RIGHT;

            // when
            Line line = gameBoard.extractLine(rowIndex, moveDirection);

            // then
            Tile[] tiles = line.getTiles();

            assertThat(tiles).hasSize(tileGridSize);
            assertThat(tiles[0]).isEqualTo(Tile.of(2));
            assertThat(tiles[1]).isEqualTo(Tile.of(4));
            assertThat(tiles[2]).isEqualTo(Tile.of(8));
        }

        @DisplayName("지정된 열의 위에서부터 아래 방향으로 Line을 추출한다.")
        @Test
        void extractLine_up() {
            // given
            int colIndex = 0;
            int tileGridSize = 3;

            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(8), TilePosition.of(0, colIndex));
            gameBoard.setTileAt(Tile.of(4), TilePosition.of(1, colIndex));
            gameBoard.setTileAt(Tile.of(2), TilePosition.of(2, colIndex));

            MoveDirection moveDirection = MoveDirection.UP;

            // when
            Line line = gameBoard.extractLine(colIndex, moveDirection);

            // then
            Tile[] tiles = line.getTiles();

            assertThat(tiles).hasSize(tileGridSize);
            assertThat(tiles[0]).isEqualTo(Tile.of(8));
            assertThat(tiles[1]).isEqualTo(Tile.of(4));
            assertThat(tiles[2]).isEqualTo(Tile.of(2));
        }


        @DisplayName("지정된 열의 아래에서부터 위 방향으로 Line을 추출한다.")
        @Test
        void extractLine_down() {
            // given
            int colIndex = 0;
            int tileGridSize = 3;

            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(8), TilePosition.of(0, colIndex));
            gameBoard.setTileAt(Tile.of(4), TilePosition.of(1, colIndex));
            gameBoard.setTileAt(Tile.of(2), TilePosition.of(2, colIndex));

            MoveDirection moveDirection = MoveDirection.DOWN;

            // when
            Line line = gameBoard.extractLine(colIndex, moveDirection);

            // then
            Tile[] tiles = line.getTiles();

            assertThat(tiles).hasSize(tileGridSize);
            assertThat(tiles[0]).isEqualTo(Tile.of(2));
            assertThat(tiles[1]).isEqualTo(Tile.of(4));
            assertThat(tiles[2]).isEqualTo(Tile.of(8));
        }
    }

    @Nested
    @DisplayName("insertLine")
    class InsertLine {
        @DisplayName("지정된 행에 Line의 요소들을 TileGrid의 왼쪽에서부터 오른쪽으로 순서대로 반영한다.")
        @Test
        void insertLine_left() {
            // given
            int rowIndex = 0;
            int tileGridSize = 3;
            GameBoard gameBoard = new GameBoard(tileGridSize);

            Tile[] tiles = {Tile.of(8), Tile.of(4), Tile.of(2)};
            MoveDirection moveDirection = MoveDirection.LEFT;
            Line line = Line.from(tiles);

            // when
            gameBoard.insertLine(line, rowIndex, moveDirection);

            // then
            assertThat(gameBoard.getTileAt(rowIndex, 0)).isEqualTo(Tile.of(8));
            assertThat(gameBoard.getTileAt(rowIndex, 1)).isEqualTo(Tile.of(4));
            assertThat(gameBoard.getTileAt(rowIndex, 2)).isEqualTo(Tile.of(2));
        }

        @DisplayName("지정된 행에 Line의 요소들을 TileGrid의 오른쪽에서부터 왼쪽으로 순서대로 반영한다.")
        @Test
        void insertLine_right() {
            // given
            int rowIndex = 0;
            int tileGridSize = 3;
            GameBoard gameBoard = new GameBoard(tileGridSize);

            Tile[] tiles = {Tile.of(8), Tile.of(4), Tile.of(2)};
            MoveDirection moveDirection = MoveDirection.RIGHT;
            Line line = Line.from(tiles);

            // when
            gameBoard.insertLine(line, rowIndex, moveDirection);

            // then
            assertThat(gameBoard.getTileAt(rowIndex, 0)).isEqualTo(Tile.of(2));
            assertThat(gameBoard.getTileAt(rowIndex, 1)).isEqualTo(Tile.of(4));
            assertThat(gameBoard.getTileAt(rowIndex, 2)).isEqualTo(Tile.of(8));
        }

        @DisplayName("지정된 열에 Line의 요소들을 TileGrid의 위에서부터 아래로 순서대로 반영한다.")
        @Test
        void insertLine_up() {
            // given
            int colIndex = 0;
            int tileGridSize = 3;
            GameBoard gameBoard = new GameBoard(tileGridSize);

            Tile[] tiles = {Tile.of(8), Tile.of(4), Tile.of(2)};
            MoveDirection moveDirection = MoveDirection.UP;
            Line line = Line.from(tiles);

            // when
            gameBoard.insertLine(line, colIndex, moveDirection);

            // then
            assertThat(gameBoard.getTileAt(0, colIndex)).isEqualTo(Tile.of(8));
            assertThat(gameBoard.getTileAt(1, colIndex)).isEqualTo(Tile.of(4));
            assertThat(gameBoard.getTileAt(2, colIndex)).isEqualTo(Tile.of(2));

        }

        @DisplayName("지정된 열에 Line의 요소들을 TileGrid의 아래에서부터 위로 순서대로 반영한다.")
        @Test
        void insertLine_down() {
            // given
            int colIndex = 0;
            int tileGridSize = 3;
            GameBoard gameBoard = new GameBoard(tileGridSize);

            Tile[] tiles = {Tile.of(8), Tile.of(4), Tile.of(2)};
            MoveDirection moveDirection = MoveDirection.DOWN;
            Line line = Line.from(tiles);

            // when
            gameBoard.insertLine(line, colIndex, moveDirection);

            // then
            assertThat(gameBoard.getTileAt(0, colIndex)).isEqualTo(Tile.of(2));
            assertThat(gameBoard.getTileAt(1, colIndex)).isEqualTo(Tile.of(4));
            assertThat(gameBoard.getTileAt(2, colIndex)).isEqualTo(Tile.of(8));

        }
    }

    @Nested
    @DisplayName("hasEmptyTile")
    class HasEmptyTile {
        @DisplayName("비어있는 타일이 있으면 true를 반환한다.")
        @Test
        void hasEmptyTile_true() {
            // given
            GameBoard gameBoard = new GameBoard(3);

            // when
            boolean hasEmptyTile = gameBoard.hasEmptyTile();

            // then
            assertThat(hasEmptyTile).isTrue();
        }

        @DisplayName("비어있는 타일이 없으면 false를 반환한다.")
        @Test
        void hasEmptyTile_false() {
            // given
            int tileGridSize = 3;
            GameBoard gameBoard = new GameBoard(tileGridSize);
            for (int i = 0; i < tileGridSize; i++) {
                for (int j = 0; j < tileGridSize; j++) {
                    gameBoard.setTileAt(Tile.of(2), TilePosition.of(i, j));
                }
            }
            // when
            boolean hasEmptyTile = gameBoard.hasEmptyTile();

            // then
            assertThat(hasEmptyTile).isFalse();
        }

    }

    @Nested
    @DisplayName("contains")
    class Contains {
        @DisplayName("찾을 타일이 TileGrid 안에 있으면 true를 반환한다.")
        @Test
        void contains_true() {
            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(2048), TilePosition.of(0, 0));

            assertThat(gameBoard.contains(Tile.of(2048))).isTrue();
        }

        @DisplayName("찾을 타일이 TileGrid 없으면 false를 반환한다.")
        @Test
        void contains_false() {
            GameBoard gameBoard = new GameBoard(3);
            gameBoard.setTileAt(Tile.of(1024), TilePosition.of(0, 0));

            assertThat(gameBoard.contains(Tile.of(2048))).isFalse();
        }
    }

    @Nested
    @DisplayName("hasEmptyOrSameAdjacentValue")
    class HasEmptyOrSameAdjacentValue {

        @DisplayName("0인 타일이 존재하면 이동 가능한 것으로 판단한다.")
        @Test
        void hasEmptyOrSameAdjacentValue_withZeroTile() {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(0)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            GameBoard gameBoard = createTileGridFrom(customBoard);

            // when
            boolean hasEmptyOrSameAdjacentValue = gameBoard.hasEmptyOrSameAdjacentValue();

            // then
            assertThat(hasEmptyOrSameAdjacentValue).isTrue();
        }

        @DisplayName("우측에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.")
        @Test
        void hasEmptyOrSameAdjacentValue_sameWithRightTile() {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(64), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(64)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            GameBoard gameBoard = createTileGridFrom(customBoard);

            // when
            boolean hasEmptyOrSameAdjacentValue = gameBoard.hasEmptyOrSameAdjacentValue();

            // then
            assertThat(hasEmptyOrSameAdjacentValue).isTrue();
        }

        @DisplayName("우측에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.")
        @Test
        void hasEmptyOrSameAdjacentValue_sameWithDownTile() {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(64), Tile.of(256), Tile.of(2)},
                    {Tile.of(8), Tile.of(64), Tile.of(128), Tile.of(64)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            GameBoard gameBoard = createTileGridFrom(customBoard);

            // when
            boolean hasEmptyOrSameAdjacentValue = gameBoard.hasEmptyOrSameAdjacentValue();

            // then
            assertThat(hasEmptyOrSameAdjacentValue).isTrue();
        }

        @DisplayName("0인 타일이 없으며, 우,하 방향으로 동일한 타일이 없으면 이동 불가능한 것으로 판단한다.")
        @Test
        void hasEmptyOrSameAdjacentValue_cannotMove() {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(16)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            GameBoard gameBoard = createTileGridFrom(customBoard);

            // when
            boolean hasEmptyOrSameAdjacentValue = gameBoard.hasEmptyOrSameAdjacentValue();

            // then
            assertThat(hasEmptyOrSameAdjacentValue).isFalse();
        }
    }

    private GameBoard createTileGridFrom(Tile[][] tiles) {
        int size = tiles.length;
        GameBoard gameBoard = new GameBoard(size);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                gameBoard.setTileAt(tiles[row][col], TilePosition.of(row, col));
            }
        }

        return gameBoard;
    }
}