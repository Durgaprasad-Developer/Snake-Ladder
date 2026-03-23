import java.util.*;

class Game {
    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private int target;

    public Game(int n, List<Player> playerList) {
        this.board = new Board(n);
        this.players = new LinkedList<>(playerList);
        this.dice = new Dice();
        this.target = n * n;
    }

    public void startGame() {
        while (players.size() > 1) {
            Player current = players.poll();

            int diceValue = dice.roll();
            System.out.println(current.name + " rolled " + diceValue);

            int nextPos = current.position + diceValue;

            if (nextPos <= target) {
                nextPos = board.getFinalPosition(nextPos);
                current.position = nextPos;
            }

            System.out.println(current.name + " is at " + current.position);

            if (current.position == target) {
                current.hasWon = true;
                System.out.println(current.name + " WON!");
            } else {
                players.offer(current);
            }
        }
    }

    public Board getBoard() {
        return board;
    }
}