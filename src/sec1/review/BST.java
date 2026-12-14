package sec1.review;

import java.util.ArrayList;

public class BST {
    private TreeNode root;

    public BST() {
        root = null;
    }

    public void add(int data) {
        if (root == null) {
            root = new TreeNode(data);
        } else {
            root.add(data);
        }
    }

    public ArrayList<Integer> inorder() {
        ArrayList<Integer> al = new ArrayList<>();
        if (root != null) {
            root.inorder(al);
        } else {
            // there's nothing to add
        }
        return al;
    }

    public int countAll(int searchValue) {
        if (root == null) {
            return 0;
        } else {
            return root.countAll(searchValue);
        }
    }

}

class TreeNode {
    private int data;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public void add(int data) {
        if (data < this.data) {
            // go to the left
            if (left == null) {
                left = new TreeNode(data);
            } else {
                left.add(data);
            }
        } else if (data > this.data) {
            // go to the right
            if (right == null) {
                right = new TreeNode(data);
            } else {
                right.add(data);
            }
        } else {
            // ignore duplicates
            System.out.println(data + " is a duplicate");
        }
    }

    public void inorder(ArrayList<Integer> al) {
        if (left != null) {
            left.inorder(al);
        }

        al.add(this.data);

        if (right != null) {
            right.inorder(al);
        }
    }

    public int countAll(int searchValue) {
        // assume we don't know that this is a BST so we
        // have to look left and right
        int count = 0;
        if (left != null) {
            count = left.countAll(searchValue);
        }

        if (this.data == searchValue) {
            count++;
        }

        if (right != null) {
            count += right.countAll(searchValue);
        }

        return count;
    }
}
