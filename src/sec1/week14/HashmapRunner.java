package sec1.week14;

import java.util.Random;

public class HashmapRunner {

    public static void main (String [] args) {
        LinearProbeMap hm = new LinearProbeMap();
        Random rand = new Random(1);
        addData(hm, rand, 9);
        System.out.println(hm.get(35));
        System.out.println(hm.get(36));

    }

    public static void addData(Hashmap h, Random rand, int count) {
        for (int i = 0; i < count; i++) {
            int key = rand.nextInt(100) + 1;
            char value = (char) rand.nextInt(97, 124);
            System.out.println("adding " + key + ": " + value);
            h.put(key, value);
            System.out.println(h);
        }
    }
}