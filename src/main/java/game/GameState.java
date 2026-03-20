package game;

import game.gamelevel.GameLevel;

public class GameState {
    private GameStatus status;
    private int moveCount;

    public GameState() {
        this.status = GameStatus.IN_PROGRESS;
        this.moveCount = 0;
    }

    public void updateWith(GameBoard board, GameLevel gameLevel, boolean isMoved) {
        if (isGameCompleted(board, gameLevel)) {
            status = GameStatus.COMPLETED;
            return;
        }
        if (isGameOver(board)) {
            status = GameStatus.FAILED;
            return;
        }
        if (isMoved) {
            moveCount++;
        }
    }

    private boolean isGameOver(GameBoard board) {
        return board.isMoveUnavailable();
    }

    private boolean isGameCompleted(GameBoard board, GameLevel gameLevel) {
        return board.isTargetNumberMade(gameLevel);
    }

    public boolean isInProgress() {
        return status == GameStatus.IN_PROGRESS;
    }

    public boolean isCompleted() {
        return status == GameStatus.COMPLETED;
    }

    public boolean isFailed() {
        return status == GameStatus.FAILED;
    }

    public int getMoveCount() {
        return moveCount;
    }
}