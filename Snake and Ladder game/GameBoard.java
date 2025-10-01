import java.util.ArrayList;
import java.util.List;

public class GameBoard {
    int size;
    List<Jumper> jumpers = new ArrayList<>();

    public GameBoard(int size) {
        this.size = size;
        jumpers.add(new Snake(32, 8));
        jumpers.add(new Snake(88, 2));
        jumpers.add(new Snake(48, 11));
        jumpers.add(new Snake(99, 31));
        jumpers.add(new Snake(56, 34));

        jumpers.add(new Ladder(24, 43));
        jumpers.add(new Ladder(52, 78));
        jumpers.add(new Ladder(44, 76));
        jumpers.add(new Ladder(78, 89));
        jumpers.add(new Ladder(32, 55));
    }
}
