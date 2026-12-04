package sec2.week14;

import java.util.HashMap;
import java.util.Random;

public class HashmapRunner {

    public static void main(String[] args) {
//       Pair p = new Pair(123, 'a');
//        System.out.println(p);
        LinearProbingMap hm = new LinearProbingMap();
        Random rand = new Random(1);
        addData(hm, rand, 9);
        System.out.println(hm);
        System.out.println(hm.get(35));
        System.out.println(hm.get(36));
//        hm.put(15, 'q');
//        System.out.println(hm);

    }

    public static void addData(Hashmap h, Random r, int count) {
        for (int i = 0; i < count; i++) {
            int key = r.nextInt(100) + 1;
            char value = (char) r.nextInt(97, 124);
            System.out.println("adding key: " + key + ": " + value);
            h.put(key, value);
        }
    }

    public static void builtInHashMap() {
        HashMap<String, String> dictionary = new HashMap<>();
        dictionary.put("algorithm", "finite sequence of unambiguous instructions");
        dictionary.put("expression", "unit of code that java can evaluate");
        System.out.println(dictionary.get("algorithm"));
        dictionary.put("algorithm", "finite sequence of instructions");
        System.out.println(dictionary.get("algorithm"));
        System.out.println(dictionary.get("algorith"));
    }

}
