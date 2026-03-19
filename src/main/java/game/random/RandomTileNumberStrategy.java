package game.random;

import java.util.Random;

public class RandomTileNumberStrategy implements TileNumberStrategy {
    private static final Random RANDOM = new Random();

    @Override
    public int generateNumber() {
        return RANDOM.nextInt(10) == 0 ? 4 : 2;
    }

}
