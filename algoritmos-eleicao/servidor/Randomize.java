package servidor;

import java.util.concurrent.ThreadLocalRandom;

public class Randomize {

    public static int random(int size) {
        return ThreadLocalRandom.current().nextInt(size);
    }

    public static boolean random() {
        return ThreadLocalRandom.current().nextBoolean();
    }
}
