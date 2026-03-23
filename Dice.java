import java.util.Random;
public class Dice {
    private static final int Max = 6;
    private Random random = new Random();

    public int roll() {
        return random.nextInt(Max) + 1;
    }
}
