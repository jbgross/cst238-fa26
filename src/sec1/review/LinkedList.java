package sec1.review;

public class LinkedList {
    private Node head;

    public LinkedList() {
        head = null;
    }

    public void add(int data) {
        if (head == null) {
            head = new Node(data);
        } else {
            head.add(data);
        }
    }

    // this is a recursive version
    public boolean search(int searchValue) {
        if (head == null) {
            return false;
        } else {
            return head.search(searchValue);
        }
    }

//    public boolean search(int searchValue) {
//        Node n = head;
//        while (n != null) {
//            if (n.getData() == searchValue) {
//                return true;
//            }
//            n = n.getNext();
//        }
//        return false;
//    }

}



class Node {
    private int data;
    private Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    public void add(int data) {
        if (next == null) {
            next = new Node(data);
        } else {
            next.add(data);
        }
    }

    public boolean search(int searchValue) {
        if (this.data == searchValue) {
            return true;
        } else if (next != null) {
            return next.search(searchValue);
        } else {
            // haven't found what we're looking for yet
            // AND there are no more nodes
            return false;
        }
    }
//
//    public int getData() {
//        return data;
//    }
//
//    public Node getNext() {
//        return next;
//    }

}
