package game.io;

import game.exception.GameException;
import game.gamelevel.GameLevel;

import java.util.Scanner;
import java.util.Set;

public class ConsoleInputHandler implements InputHandler {

    private static final Scanner SCANNER = new Scanner(System.in);
    private final Set<String> possibleCommands = Set.of("w", "a", "s", "d");

    @Override
    public GameLevel getGameLevelFromUser() {
        int selectedLevelSeq = getIntFromUser();

        int gameLevelOrdinal = selectedLevelSeq - 1;
        return GameLevel.fromOrdinal(gameLevelOrdinal);
    }

    @Override
    public String getMovingDirectionFromUser() {

        String command = getStringFromUser();
        if (!possibleCommands.contains(command)) {
            throw new GameException("잘못된 입력입니다. w,a,s,d 로 방향을 입력해주세요");
        }
        return command;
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
