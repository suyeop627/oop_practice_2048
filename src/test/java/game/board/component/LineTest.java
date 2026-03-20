package game.board.component;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LineTest {
    @Nested
    @DisplayName("merge")
    class Merge {
        @DisplayName("연속된 두 개의 같은 타일은 하나로 병합된다.")
        @Test
        void mergeTest_basic() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.of(2), Tile.empty(), Tile.empty()
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(4), Tile.empty(), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("빈 타일이 섞여 있어도 같은 값이면 무시하고 당겨서 병합된다.")
        @Test
        void mergeTest_withEmptySpace() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.empty(), Tile.empty(), Tile.of(2)
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(4), Tile.empty(), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("세 개의 같은 타일이 있으면 인덱스가 낮은 쪽(앞쪽)의 두 개만 먼저 병합된다.")
        @Test
        void mergeTest_withThreeSameTile() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.of(2), Tile.of(2), Tile.empty()
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(4), Tile.of(2), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("네 개의 같은 타일이 있으면 두 쌍으로 각각 병합된다.")
        @Test
        void mergeTest_withFourSameTile() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.of(2), Tile.of(2), Tile.of(2)
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(4), Tile.of(4), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("한 번의 이동에서 이미 병합된 타일은 연쇄적으로 다시 병합되지 않는다.")
        @Test
        void mergeTest_preventMergingChaining() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.of(2), Tile.of(4), Tile.empty()
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(4), Tile.of(4), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("병합할 타일이 없으면 빈 공간없이 붙인다..")
        @Test
        void mergeTest_slideWithNoMerging() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.empty(), Tile.of(2), Tile.empty(), Tile.of(8)
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(2), Tile.of(8), Tile.empty(), Tile.empty()
            );
        }

        @DisplayName("Line에 빈 타일이 없고, 모두 다른 값을 가지면 아무 변화도 일어나지 않는다.")
        @Test
        void mergeTest_fullLineAndDifferentValueTile() {
            // given
            Line line = Line.from(new Tile[]{
                    Tile.of(2), Tile.of(4), Tile.of(8), Tile.of(16)
            });

            // when
            Line mergedLine = line.merge();

            // then
            assertThat(mergedLine.getTiles()).containsExactly(
                    Tile.of(2), Tile.of(4), Tile.of(8), Tile.of(16)
            );
        }
    }
}