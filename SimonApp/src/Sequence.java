import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Sequence {
    private final List<Integer> seq = new ArrayList<>();
    private final Random random = new Random();

    public void reset() {
        seq.clear();
    }

    public void makeNext() {
        seq.add(random.nextInt(4)); // 0..3
    }

    public int size() {
        return seq.size();
    }

    public int get(int index) {
        return seq.get(index);
    }

    public List<Integer> getAll() {
        return new ArrayList<>(seq);
    }
}
