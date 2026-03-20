package game.state;

import game.board.GameBoardManager;
import game.level.GameLevel;

public class GameStatus {
    private GameState state;
    private int moveCount;

    public GameStatus() {
        this.state = GameState.IN_PROGRESS;
        this.moveCount = 0;
    }

    public void updateWith(GameBoardManager boardManager, GameLevel gameLevel, boolean isMoved) {
        if (isGameCompleted(boardManager, gameLevel)) {
            state = GameState.COMPLETED;
            return;
        }
        if (isGameOver(boardManager)) {
            state = GameState.FAILED;
            return;
        }
        if (isMoved) {
            moveCount++;
        }
    }

    public boolean isInProgress() {
        return state == GameState.IN_PROGRESS;
    }

    public boolean isCompleted() {
        return state == GameState.COMPLETED;
    }

    public boolean isFailed() {
        return state == GameState.FAILED;
    }

    public int getMoveCount() {
        return moveCount;
    }

    private boolean isGameOver(GameBoardManager boardManager) {
        return boardManager.isMoveUnavailable();
    }

    private boolean isGameCompleted(GameBoardManager boardManager, GameLevel gameLevel) {
        return boardManager.isTargetNumberMade(gameLevel);
    }
}