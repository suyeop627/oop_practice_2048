package game;

import game.gamelevel.GameLevel;
import game.random.RandomTilePositionStrategy;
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


    @Nested
    @DisplayName("initializeGame")
    class InitializeGame {
        private final GameBoard gameBoard = new GameBoard(new RandomTilePositionStrategy(), () -> 2);

        @DisplayName("GameLevel에 지정된 크기만큼 배열이 생성된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_generateInitialBoard(GameLevel gameLevel) {
            // given // when
            gameBoard.initializeGame(gameLevel);

            // then
            assertThat(gameBoard.getSize()).isEqualTo(gameLevel.getLengthOfSide());

        }

        @DisplayName("생성된 board 배열에 초기값 2가 2개 저장된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_assignInitialTile(GameLevel gameLevel) {
            // given // when
            gameBoard.initializeGame(gameLevel);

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


        @DisplayName("진행중(GameStatus.IN_PROGRESS) 상태가 된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_inProgress(GameLevel gameLevel) {
            // given // when
            gameBoard.initializeGame(gameLevel);

            // then
            assertThat(gameBoard.isInProgress()).isTrue();
        }
    }

    @Nested
    @DisplayName("applyUserActionOnBoardTest")
    class ApplyUserActionOnBoard {

        private GameBoard gameBoard;

        @BeforeEach
        void setUp() {
            TilePositionStrategy fakePositionStrategy = List::getFirst;
            TileNumberStrategy fakeNumberStrategy = () -> 2;

            gameBoard = new GameBoard(fakePositionStrategy, fakeNumberStrategy);
        }

        @Test
        @DisplayName("LEFT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_left() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT, GameLevel.HARD);

            // then:
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 1)).isEqualTo(2);
        }


        @Test
        @DisplayName("RIGHT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_right() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.RIGHT, GameLevel.HARD);

            // then:
            assertThat(gameBoard.getValueAt(0, 3)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("UP 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_up() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.UP, GameLevel.HARD);

            // then:
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 1)).isEqualTo(2);
        }

        @Test
        @DisplayName("DOWN 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyUserActionOnBoardTest_down() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.DOWN, GameLevel.HARD);

            // then:
            assertThat(gameBoard.getValueAt(3, 0)).isEqualTo(4);
            assertThat(gameBoard.isMovedThisTime()).isTrue();
            assertThat(gameBoard.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("지정된 방향으로 이동 후, 보드에 변화가 없다면 신규 타일은 생성되지 않는다.")
        void applyUserActionOnBoardTest_noChange() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT, GameLevel.HARD);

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
            assertThat(tileWIthValueCount).isEqualTo(2);
        }


        @Test
        @DisplayName("타일 이동 시, 동일한 value가 연속된 경우엔 진행방향의 안쪽부터 병합되며, 타일당 한번만 수행된다.")
        void applyUserActionOnBoardTest_continuousValue() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.of(2), Tile.of(2), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT, GameLevel.HARD);

            // then
            assertThat(gameBoard.getValueAt(3, 0)).isEqualTo(4);
            assertThat(gameBoard.getValueAt(3, 1)).isEqualTo(4);
            assertThat(gameBoard.getValueAt(3, 2)).isZero();
            assertThat(gameBoard.getValueAt(3, 3)).isZero();
        }


        @Test
        @DisplayName("이동 후 타일 중 하나가 TargetNumber(2048)에 도달하면 게임 상태가 COMPLETED로 변경된다.")
        void applyUserActionOnBoardTest_completed() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(1024), Tile.of(1024), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.LEFT, GameLevel.HARD);

            // then
            assertThat(gameBoard.isCompleted()).isTrue();
            assertThat(gameBoard.isInProgress()).isFalse();
        }

        @Test
        @DisplayName("보드에 빈 칸이 없고, 병합할 타일도 없으면 게임 상태가 FAILED로 변경된다.")
        void applyUserActionOnBoardTest_failed() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(8), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(16)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.UP, GameLevel.HARD);

            // then
            assertThat(gameBoard.isMovedThisTime()).isFalse();
            assertThat(gameBoard.isFailed()).isTrue();
        }

        @Test
        @DisplayName("보드에 빈칸이 없어도, 병합가능한 타일이 존재하면 IN_PROGRESS상태가 유지된다.")
        void applyUserActionOnBoardTest_fullBoardWithMergeableTile() throws Exception {
            // given
            setGameInProgress(gameBoard);

            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(16), Tile.of(16), Tile.of(4)},
                    {Tile.of(4), Tile.of(2), Tile.of(64), Tile.of(2)},
                    {Tile.of(8), Tile.of(4), Tile.of(128), Tile.of(16)},
                    {Tile.of(16), Tile.of(8), Tile.of(4), Tile.of(2)}
            };
            setCustomBoard(gameBoard, customBoard);

            // when
            gameBoard.applyUserActionOnBoard(Direction.UP, GameLevel.HARD);

            // then
            assertThat(gameBoard.isMovedThisTime()).isFalse();
            assertThat(gameBoard.isInProgress()).isTrue();
        }

    }


    private void setCustomBoard(GameBoard gameBoard, Tile[][] customBoard) throws Exception {
        Field boardField = GameBoard.class.getDeclaredField("board");
        boardField.setAccessible(true);
        boardField.set(gameBoard, customBoard);
    }

    private void setGameInProgress(GameBoard gameBoard) throws Exception {
        Field statusField = GameBoard.class.getDeclaredField("gameStatus");
        statusField.setAccessible(true);
        statusField.set(gameBoard, GameStatus.IN_PROGRESS);
    }

}