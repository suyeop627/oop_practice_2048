package game;

import game.gamelevel.GameLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameStateTest {

    private StubGameBoard stubGameBoard;
    private GameLevel gameLevel;

    @BeforeEach
    void setUp() {
        stubGameBoard = new StubGameBoard();
        gameLevel = GameLevel.HARD;
    }

    @Test
    @DisplayName("초기 생성 시 게임 상태는 IN_PROGRESS이고 이동 횟수는 0이다.")
    void initializeStateTest() {
        // given // when
        GameState gameState = new GameState();

        // then
        assertThat(gameState.isInProgress()).isTrue();
        assertThat(gameState.isCompleted()).isFalse();
        assertThat(gameState.isFailed()).isFalse();
        assertThat(gameState.getMoveCount()).isZero();
    }

    @Test
    @DisplayName("목표 숫자를 달성하면 게임 상태가 COMPLETED로 변경된다.")
    void updateWith_completed() {
        // given
        GameState gameState = new GameState();
        stubGameBoard.setTargetNumberMade(true);

        // when
        gameState.updateWith(stubGameBoard, gameLevel);

        // then
        assertThat(gameState.isCompleted()).isTrue();
        assertThat(gameState.isInProgress()).isFalse();
    }

    @Test
    @DisplayName("더 이상 이동할 수 없으면 게임 상태가 FAILED로 변경된다.")
    void updateWith_failed() {
        // given
        GameState gameState = new GameState();
        stubGameBoard.setMoveUnavailable(true);

        // when
        gameState.updateWith(stubGameBoard, gameLevel);

        // then
        assertThat(gameState.isFailed()).isTrue();
        assertThat(gameState.isInProgress()).isFalse();
    }

    @Test
    @DisplayName("타일이 이동했다면 이동 횟수가 1 증가한다.")
    void updateWith_increaseMoveCount() {
        // given
        GameState gameState = new GameState();
        stubGameBoard.setMovedThisTime(true);

        // when
        gameState.updateWith(stubGameBoard, gameLevel);

        // then
        assertThat(gameState.getMoveCount()).isEqualTo(1);
        assertThat(gameState.isInProgress()).isTrue();
    }

    @Test
    @DisplayName("타일이 이동하지 않았다면 이동 횟수가 증가하지 않는다.")
    void updateWith_moveCountNotIncreased() {
        // given
        GameState gameState = new GameState();
        stubGameBoard.setMovedThisTime(false);

        // when
        gameState.updateWith(stubGameBoard, gameLevel);

        // then
        assertThat(gameState.getMoveCount()).isZero();
    }

    @Test
    @DisplayName("목표 숫자를 달성했다면, 타일이 이동했더라도 이동 횟수가 증가하지 않고 바로 종료된다.")
    void updateGameStatus_gameEndedWithoutIncreasingMoveCount() {
        // given
        GameState gameState = new GameState();
        stubGameBoard.setTargetNumberMade(true);
        stubGameBoard.setMovedThisTime(true);

        // when
        gameState.updateWith(stubGameBoard, gameLevel);

        // then
        assertThat(gameState.isCompleted()).isTrue();
        assertThat(gameState.getMoveCount()).isZero();
    }



    //Stub test class
    private static class StubGameBoard extends GameBoard {
        private boolean targetNumberMade = false;
        private boolean moveUnavailable = false;
        private boolean movedThisTime = false;

        @Override
        public boolean isTargetNumberMade(GameLevel gameLevel) {
            return targetNumberMade;
        }

        @Override
        public boolean isMoveUnavailable() {
            return moveUnavailable;
        }

        @Override
        public boolean isMovedThisTime() {
            return movedThisTime;
        }

        public StubGameBoard() {
            super(emptyTilePositions -> null, () -> 2);
        }

        public void setTargetNumberMade(boolean targetNumberMade) {
            this.targetNumberMade = targetNumberMade;
        }

        public void setMoveUnavailable(boolean moveUnavailable) {
            this.moveUnavailable = moveUnavailable;
        }

        public void setMovedThisTime(boolean movedThisTime) {
            this.movedThisTime = movedThisTime;
        }
    }
}