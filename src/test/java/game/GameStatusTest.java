package game;

import game.board.GameBoardManager;
import game.level.GameLevel;
import game.state.GameStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameStatusTest {

    private StubGameBoardManager stubGameBoard;
    private GameLevel gameLevel;

    @BeforeEach
    void setUp() {
        stubGameBoard = new StubGameBoardManager();
        gameLevel = GameLevel.HARD;
    }

    @Test
    @DisplayName("초기 생성 시 게임 상태는 IN_PROGRESS이고 이동 횟수는 0이다.")
    void initializeTest() {
        // given // when
        GameStatus gameStatus = new GameStatus();

        // then
        assertThat(gameStatus.isInProgress()).isTrue();
        assertThat(gameStatus.isCompleted()).isFalse();
        assertThat(gameStatus.isFailed()).isFalse();
        assertThat(gameStatus.getMoveCount()).isZero();
    }

    @Nested
    @DisplayName("updateWith")
    class UpdateWith {
        @Test
        @DisplayName("목표 숫자를 달성하면 게임 상태가 COMPLETED로 변경된다.")
        void updateWith_completed() {
            // given
            GameStatus gameStatus = new GameStatus();
            stubGameBoard.setTargetNumberMade(true);
            boolean isMoved = true;
            // when
            gameStatus.updateWith(stubGameBoard, gameLevel, isMoved);

            // then
            assertThat(gameStatus.isCompleted()).isTrue();
            assertThat(gameStatus.isInProgress()).isFalse();
        }

        @Test
        @DisplayName("더 이상 이동할 수 없으면 게임 상태가 FAILED로 변경된다.")
        void updateWith_failed() {
            // given
            GameStatus gameStatus = new GameStatus();
            stubGameBoard.setMoveUnavailable(true);
            boolean isMoved = true;

            // when
            gameStatus.updateWith(stubGameBoard, gameLevel, isMoved);

            // then
            assertThat(gameStatus.isFailed()).isTrue();
            assertThat(gameStatus.isInProgress()).isFalse();
        }

        @Test
        @DisplayName("타일이 이동했다면 이동 횟수가 1 증가한다.")
        void updateWith_increaseMoveCount() {
            // given
            GameStatus gameStatus = new GameStatus();
            boolean isMoved = true;

            // when
            gameStatus.updateWith(stubGameBoard, gameLevel, isMoved);

            // then
            assertThat(gameStatus.getMoveCount()).isEqualTo(1);
            assertThat(gameStatus.isInProgress()).isTrue();
        }

        @Test
        @DisplayName("타일이 이동하지 않았다면 이동 횟수가 증가하지 않는다.")
        void updateWith_moveCountNotIncreased() {
            // given
            GameStatus gameStatus = new GameStatus();
            boolean isMoved = false;

            // when
            gameStatus.updateWith(stubGameBoard, gameLevel, isMoved);

            // then
            assertThat(gameStatus.getMoveCount()).isZero();
        }

        @Test
        @DisplayName("목표 숫자를 달성했다면, 타일이 이동했더라도 이동 횟수가 증가하지 않고 바로 종료된다.")
        void updateGameStatus_gameEndedWithoutIncreasingMoveCount() {
            // given
            GameStatus gameStatus = new GameStatus();
            stubGameBoard.setTargetNumberMade(true);
            boolean isMoved = true;

            // when
            gameStatus.updateWith(stubGameBoard, gameLevel, isMoved);

            // then
            assertThat(gameStatus.isCompleted()).isTrue();
            assertThat(gameStatus.getMoveCount()).isZero();
        }
    }

    //Stub test class
    private static class StubGameBoardManager extends GameBoardManager {
        private boolean targetNumberMade = false;
        private boolean moveUnavailable = false;

        public StubGameBoardManager() {
            super(emptyTilePositions -> null, () -> 2);
        }

        @Override
        public boolean isTargetNumberMade(GameLevel gameLevel) {
            return targetNumberMade;
        }

        @Override
        public boolean isMoveUnavailable() {
            return moveUnavailable;
        }

        public void setMoveUnavailable(boolean moveUnavailable) {
            this.moveUnavailable = moveUnavailable;
        }

        public void setTargetNumberMade(boolean targetNumberMade) {
            this.targetNumberMade = targetNumberMade;
        }
    }
}