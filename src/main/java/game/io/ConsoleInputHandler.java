package game.io;

import game.direction.MoveDirection;
import game.exception.GameException;
import game.level.GameLevel;

import java.util.Scanner;

public class ConsoleInputHandler implements InputHandler {

    private static final Scanner SCANNER = new Scanner(System.in);

    @Override
    public GameLevel getGameLevelFromUser() {
        int selectedLevelSeq = getIntFromUser();

        int gameLevelOrdinal = selectedLevelSeq - 1;
        return GameLevel.fromOrdinal(gameLevelOrdinal);
    }

    @Override
    public MoveDirection getMoveDirectionFromUser() {

        String command = getStringFromUser();

        return MoveDirection.from(command);
    }

    private int getIntFromUser() {
        try {
            return Integer.parseInt(getStringFromUser());
        } catch (NumberFormatException e) {
            throw new GameException("숫자만 입력 가능합니다.");
        }
    }

    private String getStringFromUser() {
        return SCANNER.nextLine();
    }
}
