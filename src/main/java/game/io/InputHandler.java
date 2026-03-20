package game.io;

import game.direction.MoveDirection;
import game.level.GameLevel;

public interface InputHandler {
    GameLevel getGameLevelFromUser();

    MoveDirection getMoveDirectionFromUser();
}
