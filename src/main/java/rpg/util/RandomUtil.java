package rpg.util;

import java.util.Random;

public final class RandomUtil {
    private static final Random RNG = new Random();

    private RandomUtil() {}

    public static boolean chance(double percent) {
        return RNG.nextDouble() < (percent / 100.0);
    }

    public static int nextInt(int minInclusive, int maxInclusive) {
        if (maxInclusive < minInclusive) return minInclusive;
        return minInclusive + RNG.nextInt(maxInclusive - minInclusive + 1);
    }
}
