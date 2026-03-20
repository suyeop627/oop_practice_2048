package game.level;

import game.exception.GameException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameLevelTest {

    @Nested
    @DisplayName("from")
    class from {
        @DisplayName("입력받은 ordinal에 해당하는 GameLevel을 반환한다.")
        @Test
        void fromOrdinalTest() {
            // given
            int ordinal = 0;

            // when
            GameLevel gameLevel = GameLevel.fromOrdinal(ordinal);

            // then
            assertThat(gameLevel).isEqualTo(GameLevel.VERY_EASY);
        }

        @DisplayName("입력받은 ordinal이 GameLevel의 상수 수를 초과하면 GameException을 던진다.")
        @Test
        void fromOrdinalTest_outOfBounds() {
            // given
            int ordinalOutOfRange = GameLevel.values().length;

            // when // then
            assertThatThrownBy(() -> GameLevel.fromOrdinal(ordinalOutOfRange))
                    .isInstanceOf(GameException.class)
                    .hasMessage("잘못된 입력입니다. 화면에 표시된 레벨을 선택해주세요.");
        }

        @DisplayName("입력받은 ordinal이 음수일 경우 GameException을 던진다.")
        @Test
        void fromOrdinalTest_negativeOrdinal() {
            // given
            int negativeOrdinal = -1;

            // when // then
            assertThatThrownBy(() -> GameLevel.fromOrdinal(negativeOrdinal))
                    .isInstanceOf(GameException.class)
                    .hasMessage("잘못된 입력입니다. 화면에 표시된 레벨을 선택해주세요.");
        }
    }
}