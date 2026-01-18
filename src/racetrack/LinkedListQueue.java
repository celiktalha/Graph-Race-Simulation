package racetrack;

public class LinkedListQueue {
    private int size;
    private Node first;
    private Node last;

    public LinkedListQueue() {
        size = 0;
        first = null;
        last = null;
    }

    public int first(){
        if(isEmpty()) return -1;
        return first.data;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public void enqueue(int item) {
        Node newNode = new Node(item);
        if (isEmpty()) {
            first = newNode;
        } else {
            last.next = newNode;
        }
        last = newNode;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            return -1;
        }
        Node tmp = first;
        first = first.next;
        if (first == null) last = null;
        size--;
        return tmp.data;
    }
}