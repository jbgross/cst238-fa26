package sec1.week14;

public class LinearProbeMap extends Hashmap {

    @Override
    public void put(int key, char value) {
        Pair p = new Pair(key, value);
        int index = Math.abs(key) % data.length;
//        if (data[index] == null) {
//            data[index] = p;
//        } else {
            for (int i = 0; i < data.length; i++) {
                int newIndex = (index + i) % data.length;
                if (data[newIndex] == null) {
                    System.out.println("found free space " + i + " elements further");
                    data[newIndex] = p;
                    return;
                }
            }
            System.out.println("cannot add - hashmap is full");
//        }
    }

    // need a get method
    // does the key at the index match the key we are looking for
    // if not, iterate forward


    // implement resize

}
