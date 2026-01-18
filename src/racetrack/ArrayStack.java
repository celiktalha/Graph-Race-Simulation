package racetrack;

public class ArrayStack {
    int array[];
    int top;

    public ArrayStack(int N) {
        array = new int[N];
        top = -1;
    }

    public void push(int element) {
        if (!isFull()) {
            top++;
            array[top] = element;
        }
    }

    public int pop() {
        if (!isEmpty()) {
            top--;
            return array[top + 1];
        }
        return -400000000;
    }

    public int top() {
        return array[top];
    }

    public boolean isFull() {
        return (top == array.length - 1);
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public int size() {
        return top + 1;
    }
}