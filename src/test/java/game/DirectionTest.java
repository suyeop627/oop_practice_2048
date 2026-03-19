package game;

import game.exception.GameException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DirectionTest {

    @DisplayName("대소문자 구분 없이 w,s,d,f에 대한 Direction을 반환한다.")
    @ParameterizedTest(name = "{index} - command=''{0}'' converted to {1}")
    @CsvSource({"w,UP", "W,UP", "s, DOWN", "S, DOWN", "a, LEFT", "A, LEFT", "d, RIGHT", "D, RIGHT"})
    void fromTest(String command, Direction expectedDirection) {
        // given // when
        Direction direction = Direction.from(command);

        // then
        assertThat(direction).isEqualTo(expectedDirection);
    }


    @DisplayName("w,s,d,f가 아닌 문자가 입력된 경우 GameException을 던진다.")
    @ParameterizedTest
    @ValueSource(strings = {"1", "aa", "q"})
    void fromTest_wrongCommand(String command) {
        // given
        String wrongCommand = "";

        // when // then
        assertThatThrownBy(() -> Direction.from(wrongCommand))
                .isInstanceOf(GameException.class)
                .hasMessage("잘못된 방향을 입력했습니다. w(상),s(하),d(좌),a(우) 로 방향을 입력해주세요.");
    }


}