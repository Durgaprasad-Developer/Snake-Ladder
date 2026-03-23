import java.util.*;

public class Main {
    public static void main(String[] args) {

        int n = 10;
        int x = 2;

        List<Player> players = new ArrayList<>();
        players.add(new Player("A"));
        players.add(new Player("B"));

        Game game = new Game(n, players);

        BoardInitializer.initialize(game.getBoard(), n);

        game.startGame();
    }
}