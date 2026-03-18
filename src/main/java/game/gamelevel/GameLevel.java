package game.gamelevel;

import game.exception.GameException;

public enum GameLevel {
    VERY_EASY(5, 256),
    EASY(4, 512),
    MIDDLE(4, 1028),
    HARD(4, 2048),
    ;

    private final int lengthOfSide;
    private final int targetNumber;

    GameLevel(int lengthOfSide, int targetNumber) {
        this.lengthOfSide = lengthOfSide;
        this.targetNumber = targetNumber;
    }

    public static GameLevel fromOrdinal(int ordinal) {
        GameLevel[] gameLevels = GameLevel.values();
        if (ordinal < 0 || ordinal >= gameLevels.length) {
            throw new GameException("잘못된 입력입니다. 화면에 표시된 레벨을 선택해주세요.");
        }
        return gameLevels[ordinal];
    }

    public int getLengthOfSide() {
        return lengthOfSide;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public String getDiscription() {
        return String.format(
                "%s (board size: %d * %d, target number: %d)%n",
                name(),
                getLengthOfSide(),
                getLengthOfSide(),
                getTargetNumber()
        );
    }
}
