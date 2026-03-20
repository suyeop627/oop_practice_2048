package game.direction;

import game.board.component.TilePosition;
import game.exception.GameException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoveDirectionTest {

    private static final int BOARD_SIZE = 4;

    @Nested
    @DisplayName("toBoardPosition")
    class toBoardPosition {
        @Test
        @DisplayName("UP인 경우, 1차원 인덱스를 특정 열의 '위에서 아래' 방향 2차원 좌표로 변환한다")
        void toBoardPosition_Up() {
            // given
            int lineIndexInBoard = 1; //board의 col index

            // when // then
            //line 의 첫 요소 -> board의 맨 위 col
            assertThat(MoveDirection.UP.toBoardPosition(lineIndexInBoard, 0, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(0, 1));

            //line의 마지막 요소 -> board의 맨 아래 col
            assertThat(MoveDirection.UP.toBoardPosition(lineIndexInBoard, 3, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(3, 1));
        }

        @Test
        @DisplayName("DOWN인 경우, 1차원 인덱스를 특정 열(Col)의 '아래에서 위' 방향 2차원 좌표로 변환한다")
        void toBoardPosition_Down() {
            // given
            int lineIndexInBoard = 1; //board의 col index

            // when // then
            //line 의 첫 요소 -> board의 맨 아래 col
            assertThat(MoveDirection.DOWN.toBoardPosition(lineIndexInBoard, 0, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(3, 1));

            //line 의 마지막 요소 -> board의 위 col
            assertThat(MoveDirection.DOWN.toBoardPosition(lineIndexInBoard, 3, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(0, 1));
        }

        @Test
        @DisplayName("LEFT 인 경우, 1차원 인덱스를 특정 행의 '왼쪽에서 오른쪽' 방향 2차원 좌표로 변환한다")
        void toBoardPosition_Left() {
            // given
            int lineIndexInBoard = 2; // board의 row index

            // when // then
            //line 의 첫 요소 -> board의 맨 왼쪽 row
            assertThat(MoveDirection.LEFT.toBoardPosition(lineIndexInBoard, 0, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(2, 0));

            //line 의 마지막 요소 -> board의 맨 오른쪽 row
            assertThat(MoveDirection.LEFT.toBoardPosition(lineIndexInBoard, 3, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(2, 3));
        }

        @Test
        @DisplayName("RIGHT인 경우, 1차원 인덱스를 특정 행의 '오른쪽에서 왼쪽' 방향 2차원 좌표로 변환한다")
        void toBoardPosition_Right() {
            // given
            int lineIndexInBoard = 2; // board의 row index

            // when // then
            //line 의 첫 요소 -> board의 맨 오른쪽 row
            assertThat(MoveDirection.RIGHT.toBoardPosition(lineIndexInBoard, 0, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(2, 3));

            //line 의 마지막 요소 -> board의 맨 오른쪽 row
            assertThat(MoveDirection.RIGHT.toBoardPosition(lineIndexInBoard, 3, BOARD_SIZE))
                    .isEqualTo(TilePosition.of(2, 0));
        }
    }

    @Nested
    @DisplayName("from")
    class from {
        @DisplayName("대소문자 구분 없이 w,a,s,d에 대한 Direction을 반환한다.")
        @ParameterizedTest(name = "{index} - command=''{0}'' converted to {1}")
        @CsvSource({"w,UP", "W,UP", "s, DOWN", "S, DOWN", "a, LEFT", "A, LEFT", "d, RIGHT", "D, RIGHT"})
        void fromTest(String command, MoveDirection expectedMoveDirection) {
            // given // when
            MoveDirection moveDirection = MoveDirection.from(command);

            // then
            assertThat(moveDirection).isEqualTo(expectedMoveDirection);
        }


        @DisplayName("w,a,s,d가 아닌 문자가 입력된 경우 GameException을 던진다.")
        @ParameterizedTest
        @ValueSource(strings = {"1", "aa", "q"})
        void fromTest_wrongCommand(String wrongCommand) {
            // given // when // then
            assertThatThrownBy(() -> MoveDirection.from(wrongCommand))
                    .isInstanceOf(GameException.class)
                    .hasMessage("잘못된 방향을 입력했습니다. w(상),s(하),a(좌),d(우) 로 방향을 입력해주세요.");
        }
    }
}