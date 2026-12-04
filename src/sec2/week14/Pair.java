package sec2.week14;

public class Pair {
    public final int key;
    public final char value;

    public Pair(int key, char value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return String.format("(%d: %c)", key, value);
    }

}
