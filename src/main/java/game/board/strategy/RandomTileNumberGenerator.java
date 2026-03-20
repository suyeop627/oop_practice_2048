package game.board.strategy;

import java.util.Random;

public class RandomTileNumberGenerator implements TileNumberGenerator {
    private static final Random RANDOM = new Random();

    @Override
    public int generateNumber() {
        return RANDOM.nextInt(10) == 0 ? 4 : 2;
    }

}
