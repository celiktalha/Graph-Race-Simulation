package racetrack;

import java.util.Random;

public class Checkpoint {
    private int id;
    private int ruleType;
    // 0: Heap (Öncelik), 1: Queue (İlk Gelen), 2: Stack (Son Gelen)

    // Gereksinim: "Each rule handled by certain data structure"
    private MaxHeap heap;
    private LinkedListQueue queue;
    private ArrayStack stack;

    public Checkpoint(int id, int capacityN) {
        this.id = id;
        if (id == 0) {
            this.ruleType = 0; // Başlangıç noktası: Öncelikli geçiş
        }
        else if (id == 10 || id == 15) {
            this.ruleType = -1; // Özel duraklar (Kural yok, işlem var)
        }
        else {
            Random rand = new Random();
            this.ruleType = rand.nextInt(3);
        }

        // Seçilen kurala göre sadece ilgili veri yapısını başlat
        if (ruleType == 0) heap = new MaxHeap(capacityN);
        else if (ruleType == 1) queue = new LinkedListQueue();
        else if (ruleType == 2) stack = new ArrayStack(capacityN);
    }

    public void addCar(int carId) {
        if (ruleType == 0) {
            if (id == 0) heap.insert(carId * -1);
            else heap.insert(carId);

        }
        else if (ruleType == 1) {
            queue.enqueue(carId);

        }
        else if (ruleType == 2) {
            stack.push(carId);
        }
    }

    public int outNextCar() {
        if (ruleType == 0) {
            if (heap.isEmpty()) return -1;
            int val = heap.delMax();
            if (id == 0) {
                return val * -1;
            }
            return val;

        }
        else if (ruleType == 1) {
            if (queue.isEmpty())
            {
                return -1;
            }
            return queue.dequeue();

        }
        else if (ruleType == 2) {
            if (stack.isEmpty()) {
                return -1;
            }
            return stack.pop();
        }
        return -1;
    }

    public boolean isEmpty() {
        if (ruleType == 0) {
            return heap.isEmpty();
        }
        if (ruleType == 1) {
            return queue.isEmpty();
        }
        if (ruleType == 2) {
            return stack.isEmpty();
        }
        return true;
    }

    public int getRuleType() {
        return ruleType;
    }
}