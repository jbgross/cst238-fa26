package sec2.week14;

public class LinearProbingMap extends Hashmap {

    // 1. copy this code
    // 2. get it running
    // 3. see if you understand how hashmap and linear probing work
    // 4. Override the get method in LinearProbingMap
    // 5. Implement resize in LinearProbingMap

    @Override
    public void put(int key, char value) {
        Pair p = new Pair(key, value);
        int startingIndex = Math.abs(key) % data.length;
        for (int i = 0; i < data.length; i++) {
            int index = (startingIndex + i) % data.length;
            if (data[index] == null) {
                data[index] = p;
                System.out.println("found space at offset of " + i);
                return;
            }
        }
        System.out.println("hashmap full, can't add " + p);

    }
}
