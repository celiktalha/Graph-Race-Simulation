package racetrack;

public class MaxHeap {
    int[] heap;
    int N = 0;

    public MaxHeap(int capacity) {
        heap = new int[capacity + 1]; // 1-based indexing için +1
    }

    public boolean isEmpty() {
        return N == 0;
    }

    public int size() {
        return N;
    }

    public void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void swim(int k) {
        while (k > 1 && heap[k] > heap[k / 2]) {
            swap(k, k / 2);
            k = k / 2;
        }
    }

    private void sink(int k) {
        while (2 * k <= N) {
            int j = 2 * k;
            if (j < N && heap[j] < heap[j + 1]) {
                j++;
            }
            if (heap[k] >= heap[j]) {
                break;
            }
            swap(k, j);
            k = j;
        }
    }

    public void insert(int key) {
        heap[++N] = key;
        swim(N);
    }

    public int delMax() {
        int max = heap[1];
        swap(1, N);
        N--;
        sink(1);
        return max;
    }
}