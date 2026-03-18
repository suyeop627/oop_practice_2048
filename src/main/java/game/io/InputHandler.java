package game.io;

import game.Direction;
import game.gamelevel.GameLevel;

public interface InputHandler {
    GameLevel getGameLevelFromUser();

    Direction getMovingDirectionFromUser();
}
