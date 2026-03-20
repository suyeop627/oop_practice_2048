package game.board;

import game.board.component.Tile;
import game.board.component.TilePosition;
import game.board.strategy.TileNumberGenerator;
import game.board.strategy.TilePositionSelector;
import game.direction.MoveDirection;
import game.level.GameLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.lang.reflect.Field;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GameBoardManagerTest {
    private GameBoardManager gameBoardManager;

    @BeforeEach
    void setUp() {
        TilePositionSelector fakeTilePositionSelector = List::getFirst;
        TileNumberGenerator fackTileNumberGenerator = () -> 2;

        gameBoardManager = new GameBoardManager(fakeTilePositionSelector, fackTileNumberGenerator);
    }

    @Nested
    @DisplayName("initializeGame")
    class InitializeGame {

        @DisplayName("GameLevel에 지정된 크기만큼 배열이 생성된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_generateInitialBoard(GameLevel gameLevel) {
            // given // when
            gameBoardManager.initializeGame(gameLevel);

            // then
            assertThat(gameBoardManager.getGameBoardSize()).isEqualTo(gameLevel.getLengthOfSide());

        }

        @DisplayName("생성된 board 배열에 초기값 2가 2개 저장된다.")
        @ParameterizedTest
        @EnumSource(GameLevel.class)
        void initializeGameTest_assignInitialTile(GameLevel gameLevel) {
            // given // when
            gameBoardManager.initializeGame(gameLevel);

            // then
            int initialValue = 0;
            int zeroValue = 0;
            int size = gameBoardManager.getGameBoardSize();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    int value = gameBoardManager.getValueAt(row, col);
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
    @DisplayName("applyOnGameBoardTest")
    class ApplyOnGameBoardTest {

        @Test
        @DisplayName("LEFT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyOnGameBoard_left() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.LEFT);

            // then
            assertThat(gameBoardManager.getValueAt(0, 0)).isEqualTo(4);
            assertThat(isMoved).isTrue();
            assertThat(gameBoardManager.getValueAt(0, 1)).isEqualTo(2);
        }


        @Test
        @DisplayName("RIGHT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyOnGameBoard_right() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.RIGHT);

            // then
            assertThat(gameBoardManager.getValueAt(0, 3)).isEqualTo(4);
            assertThat(isMoved).isTrue();
            assertThat(gameBoardManager.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("UP 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyOnGameBoard_up() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.UP);

            // then
            assertThat(gameBoardManager.getValueAt(0, 0)).isEqualTo(4);
            assertThat(isMoved).isTrue();
            assertThat(gameBoardManager.getValueAt(0, 1)).isEqualTo(2);
        }

        @Test
        @DisplayName("DOWN 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.")
        void applyOnGameBoard_down() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.DOWN);

            // then
            assertThat(gameBoardManager.getValueAt(3, 0)).isEqualTo(4);
            assertThat(isMoved).isTrue();
            assertThat(gameBoardManager.getValueAt(0, 0)).isEqualTo(2);
        }

        @Test
        @DisplayName("지정된 방향으로 이동 후, 보드에 변화가 없다면 신규 타일은 생성되지 않는다.")
        void applyOnGameBoard_noChange() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.LEFT);

            // then
            assertThat(gameBoardManager.getValueAt(0, 0)).isEqualTo(2);
            assertThat(gameBoardManager.getValueAt(1, 0)).isEqualTo(2);

            int tileWIthValueCount = 0;
            for (int row = 0; row < gameBoardManager.getGameBoardSize(); row++) {
                for (int col = 0; col < gameBoardManager.getGameBoardSize(); col++) {
                    if (gameBoardManager.getValueAt(row, col) != 0) {
                        tileWIthValueCount++;
                    }
                }
            }

            assertThat(isMoved).isFalse();
            assertThat(tileWIthValueCount).isEqualTo(2);
        }


        @Test
        @DisplayName("타일 이동 시, 동일한 value가 연속된 경우엔 진행방향의 안쪽부터 병합되며, 타일당 한번만 수행된다.")
        void applyOnGameBoard_continuousValue() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.of(2), Tile.of(2), Tile.of(2), Tile.of(2)}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean isMoved = gameBoardManager.applyOnGameBoard(MoveDirection.LEFT);

            // then
            assertThat(isMoved).isTrue();
            assertThat(gameBoardManager.getValueAt(3, 0)).isEqualTo(4);
            assertThat(gameBoardManager.getValueAt(3, 1)).isEqualTo(4);
            assertThat(gameBoardManager.getValueAt(3, 2)).isZero();
            assertThat(gameBoardManager.getValueAt(3, 3)).isZero();
        }

    }

    @Nested
    @DisplayName("isTargetNumberMade")
    class isTargetNumberMade {
        @DisplayName("목표 숫자가 존재하면 true를 반환한다.")
        @Test
        void isTargetNumberMade_true() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(2048), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean targetNumberMade = gameBoardManager.isTargetNumberMade(GameLevel.HARD);

            // then
            assertThat(targetNumberMade).isTrue();
        }

        @DisplayName("목표 숫자가 존재하지 않으면 false를 반환한다.")
        @Test
        void isTargetNumberMade_false() throws Exception {
            // given
            Tile[][] customBoard = {
                    {Tile.of(1024), Tile.empty(), Tile.empty(), Tile.empty()}, // 2048이 아님
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()},
                    {Tile.empty(), Tile.empty(), Tile.empty(), Tile.empty()}
            };
            setCustomTileGridOnGameBoard(gameBoardManager, customBoard);

            // when
            boolean targetNumberMade = gameBoardManager.isTargetNumberMade(GameLevel.HARD);

            // then
            assertThat(targetNumberMade).isFalse();
        }

    }

    private void setCustomTileGridOnGameBoard(GameBoardManager gameBoardManager, Tile[][] customBoard) throws Exception {
        int size = customBoard.length;
        GameBoard gameBoard = new GameBoard(size);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                gameBoard.setTileAt(customBoard[row][col], TilePosition.of(row, col));
            }
        }

        Field gameBoardField = GameBoardManager.class.getDeclaredField("gameBoard");
        gameBoardField.setAccessible(true);
        gameBoardField.set(gameBoardManager, gameBoard);
    }
}