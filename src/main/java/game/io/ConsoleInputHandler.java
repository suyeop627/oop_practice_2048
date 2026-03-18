package game.io;

import game.exception.GameException;

import java.util.Scanner;
import java.util.Set;

public class ConsoleInputHandler implements InputHandler {

    private final Scanner SCANNER = new Scanner(System.in);
    private final Set<String> possibleCommands = Set.of("w", "a", "s", "d");

    @Override
    public int getTargetNumberFromUser() {
        String level = SCANNER.nextLine();
        int targetNumber = -1;
        switch (level) {
            case "1" -> targetNumber = 128;
            case "2" -> targetNumber = 256;
            case "3" -> targetNumber = 512;
            case "4" -> targetNumber = 1024;
            case "5" -> targetNumber = 2048;
            case "test" -> targetNumber = 16;
            default -> throw new GameException("잘못된 입력입니다. 화면에 표시된 레벨을 선택해주세요.");
        }
        return targetNumber;
    }

    @Override
    public String getUserActionForMovingTiles() {

        String command = SCANNER.nextLine();
        if(!possibleCommands.contains(command)) {
            throw new GameException("잘못된 입력입니다. w,a,s,d 로 방향을 입력해주세요");
        }
        return command;
    }
}
