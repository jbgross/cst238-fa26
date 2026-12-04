package sec1.week14;

public class ResizeMap extends Hashmap {

    @Override
    public void put(int key, char value) {
        Pair p = new Pair(key, value);
        int index = Math.abs(key) % data.length;
        while (data[index] != null) {
            resize();
            index = Math.abs(key) % data.length;
        }
        data[index] = p;
    }

    public void resize() {
        Pair [] resizeArray = new Pair[data.length * 2];
        System.out.println("resize from " + data.length + " to " + resizeArray.length);

        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) {
                continue;
            } else {
                Pair p = data[i];
                int index = Math.abs(p.key) % resizeArray.length;
                resizeArray[index] = p;
            }
        }
        data = resizeArray;
    }
}
