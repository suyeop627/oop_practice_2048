package game.board.component;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TileTest {

    @Nested
    @DisplayName("hasSameValueWith")
    class HasSameValueWith {

        @DisplayName("두 Tile이 0이 아닌 동일한 value를 가진 경우 동일한 value를 가진것으로 취급한다.")
        @Test
        void hasSameValueWith() {
            // given
            Tile tile1 = Tile.of(2);
            Tile tile2 = Tile.of(2);

            // when
            boolean isSameValue = tile1.hasSameValueWith(tile2);

            // then
            assertThat(isSameValue).isTrue();
        }

        @DisplayName("두 Tile이 모두 0을 가진 경우 같은 value를 가지지 않은 것으로 취급한다.")
        @Test
        void hasSameValueWith_zero() {
            // given
            Tile tile1 = Tile.of(0);
            Tile tile2 = Tile.of(0);

            // when
            boolean isSameValue = tile1.hasSameValueWith(tile2);

            // then
            assertThat(isSameValue).isFalse();
        }
    }

    @Nested
    @DisplayName("merge")
    class Merge {

        @DisplayName("동일한 value를 가진 두 객체 병합 시, 두 value값을 합친 새로운 객체를 반환한다.")
        @Test
        void merge_sameValue() {
            // given
            Tile tile1 = Tile.of(2);
            Tile tile2 = Tile.of(2);

            // when
            Tile mergedTile = tile1.merge(tile2);

            // then
            assertThat(mergedTile.getValue()).isEqualTo(tile1.getValue() + tile2.getValue());
            assertThat(mergedTile)
                    .isNotSameAs(tile1)
                    .isNotSameAs(tile2);
        }

        @DisplayName("서로 다른 value를 가진 두 객체 병합 시, IllegalArgumentException을 던진다.")
        @Test
        void merge_notSameValue() {
            // given
            Tile tile1 = Tile.of(2);
            Tile tile2 = Tile.of(4);

            // when //then
            assertThatThrownBy(() -> tile1.merge(tile2))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("서로 다른 타일은 병합할 수 없습니다.");
        }
    }
}