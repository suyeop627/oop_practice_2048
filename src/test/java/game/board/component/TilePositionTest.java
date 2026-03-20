package game.board.component;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TilePositionTest {
    @DisplayName("of: TilePosition의 좌표에 0 미만의 값이 들어갈 경우 IllegalArgumentException을 던진다.")
    @Test
    void ofTest_negativePosition() {
        // given
        int negativeRowIndex = -1;
        int negativeColIndex = -1;

        // when // then
        assertThatThrownBy(() -> TilePosition.of(negativeRowIndex, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Tile의 좌표는 0 이상이어야 합니다.");
        assertThatThrownBy(() -> TilePosition.of(0, negativeColIndex))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Tile의 좌표는 0 이상이어야 합니다.");
    }

}