import java.util.Random;
class BoardInitializer {

    public static void initialize(Board board, int n) {
        Random rand = new Random();
        int limit = n * n;

        int count = n;

        // Snakes
        for (int i = 0; i < count; i++) {
            int head = rand.nextInt(limit - 1) + 2;
            int tail = rand.nextInt(head - 1) + 1;

            board.addJump(new Snake(head, tail));
        }

        // Ladders
        for (int i = 0; i < count; i++) {
            int start = rand.nextInt(limit - 1) + 1;
            int end = rand.nextInt(limit - start) + start + 1;

            board.addJump(new Ladder(start, end));
        }
    }
}