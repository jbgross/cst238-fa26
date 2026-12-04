package sec1.week14;

public class Hashmap {

    Pair [] data;

    public Hashmap () {
        data = new Pair[8];
    }

    public void put(int key, char value) {
        Pair p = new Pair(key, value);
        // hashing - turn arbitrary data into an integer
        // hashCode() - return an int
        // get index from key
        int index = Math.abs(key) % data.length;
        if (data[index] != null) {
            throw new RuntimeException("key collision for index " + index);
        }
        data[index] = p;
    }

    // constant time - O(1)
    public char get(int key) {
        int index = Math.abs(key) % data.length;
        if (data[index] != null) {
            return data[index].value;
        } else {
            return '0';
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) {
                sb.append(i).append(": empty\n");
            } else {
                sb.append(i).append(": ").append(data[i]).append("\n");
            }
        }

        return sb.toString();
    }
}
