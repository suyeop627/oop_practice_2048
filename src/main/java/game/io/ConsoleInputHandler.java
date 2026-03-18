package game.io;

import game.Direction;
import game.exception.GameException;
import game.gamelevel.GameLevel;

import java.util.Scanner;
import java.util.Set;

public class ConsoleInputHandler implements InputHandler {

    private static final Scanner SCANNER = new Scanner(System.in);

    @Override
    public GameLevel getGameLevelFromUser() {
        int selectedLevelSeq = getIntFromUser();

        int gameLevelOrdinal = selectedLevelSeq - 1;
        return GameLevel.fromOrdinal(gameLevelOrdinal);
    }

    @Override
    public Direction getMovingDirectionFromUser() {

        String command = getStringFromUser();

        return Direction.from(command);
    }

    private String getStringFromUser() {
        return SCANNER.nextLine();
    }

    private int getIntFromUser() {
        try {
            return Integer.parseInt(getStringFromUser());
        } catch (NumberFormatException e) {
            throw new GameException("숫자만 입력 가능합니다.");
        }
    }
}
