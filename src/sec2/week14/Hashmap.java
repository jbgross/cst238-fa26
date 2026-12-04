package sec2.week14;

public class Hashmap {

    // options for collision
    // 0. crash
    // 1. resize
    // 2. find an empty slot - probing
    // 3. chaining - linked list
    Pair [] data;

    public Hashmap() {
        data = new Pair[8];
    }


    public void put(int key, char value) {
        Pair p = new Pair(key, value);
        // convert key to a positive integer - hashing
        // convert that to a valid index
        // collision - two keys hash to the same value or index
        int index = Math.abs(key) % data.length;
        if (data[index] != null) {
            System.out.println("collision at index " + index);
//            throw new RuntimeException("collision at index " + index);
            resize();
            index = Math.abs(key) % data.length;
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

    public void resize() {
        Pair [] newArray = new Pair[data.length * 2];
        System.out.println("Resizing from " + data.length + " to " + newArray.length);
        for (int i = 0; i < data.length; i++) {
            Pair p = data[i];
            if (p == null) {
                continue;
            } else {
                int index = Math.abs(p.key) % newArray.length;
                newArray[i] = p;
            }
        }

        data = newArray;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            Pair p = data[i];
            sb.append(i).append(": ");
            if(p == null) {
                sb.append("empty");
            } else {
                sb.append(p);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
