package sec1.review;

import java.util.ArrayList;
import java.util.Random;

public class Review {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();

        BST bst = new BST();
        Random rand = new Random(-7);
        for (int i = 0; i < 10; i++) {
            int addValue = rand.nextInt(1,21);
            System.out.println("adding " + addValue);
            bst.add(addValue);
        }

        System.out.println("done");
        ArrayList<Integer> data = bst.inorder();
        System.out.println(data);
    }
}
