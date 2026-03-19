package game;

import game.gamelevel.GameLevel;
import game.random.TileNumberStrategy;
import game.random.TilePositionStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.lang.reflect.Field;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GameBoardTest {
    private GameBoard gameBoard;

    @BeforeEach
    void setUp() {
        TilePositionStrategy fakePositionStrategy = List::getFirst;
        TileNumberStrategy fakeNumberStrategy = () -> 2;

        gameBoard = new GameBoard(fakePositionStrategy, fakeNumberStrategy);
    }

    @Nested
    @DisplayName("initializeGame")
    class InitializeGame {

        @DisplayName("GameLevel에 지정된 크기만큼 배열이 생성된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_generateInitialBoard(GameLevel gameLevel) {
            // given // when
            gameBoard.initializeGameBoard(gameLevel);

            // then
            assertThat(gameBoard.getSize()).isEqualTo(gameLevel.getLengthOfSide());

        }

        @DisplayName("생성된 board 배열에 초기값 2가 2개 저장된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_assignInitialTile(GameLevel gameLevel) {
            // given // when
            gameBoard.initializeGameBoard(gameLevel);

            // then
            int initialValue = 0;
            int zeroValue = 0;
            int size = gameBoard.getSize();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    int value = gameBoard.getValueAt(row, col);
                    if (value == 2) {
                        initialValue++;
                    } else if (value == 0) {
                        zeroValue++;
                    }
                }
            }
            assertThat(initialValue).isEqualTo(2);
            assertThat(zeroValue).isEqualTo(size * size - initialValue);
        }
    }

    @Nested
    @DisplayName("applyUserActionOnBoardTest")
    class ApplyUserActionOnBoard {

        @Test
        @DisplayName("LEFT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_left() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT);

            // then:
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 1)).isEqualTo(2);
        }


        @Test
        @DisplayName("RIGHT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_right() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.RIGHT);

            // then:
            assertThat(gameBoard.getValueAt(0, 3)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("UP 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_up() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.UP);

            // then:
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 1)).isEqualTo(2);
        }

        @Test
        @DisplayName("DOWN 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_down() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.DOWN);

            // then:
            assertThat(gameBoard.getValueAt(3, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("지정된 방향으로 이동 후, 보드에 변화가 없다면 신규 타일은 생성되지 않는다.")
        void applyUserActionOnBoardTest_noChange() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT);

            // then
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(2);
            assertThat(gameBoard.getValueAt(1, 0)).isEqualTo(2);

            int tileWIthValueCount = 0;
            for (int row = 0; row < gameBoard.getSize(); row++) {
                for (int col = 0; col < gameBoard.getSize(); col++) {
                    if (gameBoard.getValueAt(row, col) != 0) {
                        tileWIthValueCount++;
                    }
                }
            }

            assertThat(gameBoard.isMovedThisTime()).isFalse();
            assertThat(tileWIthValueCount).isEqualTo(2);
        }


        @Test
        @DisplayName("타일 이동 시, 동일한 value가 연속된 경우엔 진행방향의 안쪽부터 병합되며, 타일당 한번만 수행된다.")
        void applyUserActionOnBoardTest_continuousValue() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.of(2), Tile.of(2), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT);

            // then
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(3, 0)).isEqualTo(4);
            assertThat(gameBoard.getValueAt(3, 1)).isEqualTo(4);
            assertThat(gameBoard.getValueAt(3, 2)).isZero();
            assertThat(gameBoard.getValueAt(3, 3)).isZero();
        }

    }

    @Nested
    @DisplayName("isTargetNumberMade")
    class isTargetNumberMade {
        @DisplayName("목표 숫자의 존재 여부를 확인한다.")
        @Test
        void isTargetNumberMade_true() throws Exception {
            // given
            TilePositionStrategy fakePositionStrategy = List::getFirst;
            TileNumberStrategy fakeNumberStrategy = () -> 2;

            GameBoard gameBoard = new GameBoard(fakePositionStrategy, fakeNumberStrategy);

            Tile[][] customBoard = {
                    {Tile.of(2048), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean targetNumberMade = gameBoard.isTargetNumberMade(GameLevel.HARD);

            // then
            assertThat(targetNumberMade).isTrue();
        }

        @DisplayName("목표 숫자가 존재하지 않으면 false를 반환한다.")
        @Test
        void isTargetNumberMade_false() throws Exception {
            // given
            TilePositionStrategy fakePositionStrategy = List::getFirst;
            TileNumberStrategy fakeNumberStrategy = () -> 2;
            GameBoard gameBoard = new GameBoard(fakePositionStrategy, fakeNumberStrategy);

            Tile[][] customBoard = {
                    {Tile.of(1024), Tile.empty(), Tile.empty(), Tile.empty()}, // 2048이 아님
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean targetNumberMade = gameBoard.isTargetNumberMade(GameLevel.HARD);

            // then
            assertThat(targetNumberMade).isFalse();
        }

    }


    @Nested
    @DisplayName("isMoveUnavailable")
    class IsMoveUnavailable {

        @DisplayName("0인 타일이 존재하면 이동 가능한 것으로 판단한다.")
        @Test
        void isMoveUnavailable_withZeroTile() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(0)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean moveUnavailable = gameBoard.isMoveUnavailable();

            // then
            assertThat(moveUnavailable).isFalse();
        }

        @DisplayName("우측에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.")
        @Test
        void isMoveUnavailable_sameWithRightTile() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(64), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(64)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean moveUnavailable = gameBoard.isMoveUnavailable();

            // then
            assertThat(moveUnavailable).isFalse();
        }

        @DisplayName("우측에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.")
        @Test
        void isMoveUnavailable_sameWithDownTile() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(64), Tile.of(256), Tile.of(2)},
                    {Tile.of(8), Tile.of(64), Tile.of(128), Tile.of(64)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean moveUnavailable = gameBoard.isMoveUnavailable();

            // then
            assertThat(moveUnavailable).isFalse();
        }

        //합쳐질게 없는 경우
        @DisplayName("0인 타일이 없으며, 우,하 방향으로 동일한 타일이 없으면 이동 불가능한 것으로 판단한다.")
        @Test
        void isMoveUnavailable_cannotMove() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(16)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            boolean moveUnavailable = gameBoard.isMoveUnavailable();

            // then
            assertThat(moveUnavailable).isTrue();
        }
    }

    private void setCustomBoard(GameBoard gameBoard, Tile[][] customBoard) throws Exception {
        int size = customBoard.length;
        TileGrid tileGrid = new TileGrid(size);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                tileGrid.setTileAt(customBoard[row][col], TilePosition.of(row, col));
            }
        }

        Field tileGridField = GameBoard.class.getDeclaredField("tileGrid");
        tileGridField.setAccessible(true);
        tileGridField.set(gameBoard, tileGrid);
    }
}