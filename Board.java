import java.util.*;
public class Board {
    int size;
    Map<Integer, Jump> jumps = new HashMap<>();

    public Board(int size) {
        this.size = size;
    }

    public void addJump(Jump jump) {
        jumps.put(jump.start, jump);
    }

    public int getFinalPosition(int position) {
        if(jumps.containsKey(position)) {
            Jump jump = jumps.get(position);
            return jump.end;
        }
        return position;
    }
}
