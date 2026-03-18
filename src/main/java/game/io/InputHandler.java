package game.io;

import game.gamelevel.GameLevel;

public interface InputHandler {
    GameLevel getGameLevelFromUser();

    String getMovingDirectionFromUser();
}
