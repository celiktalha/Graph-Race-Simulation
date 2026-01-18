package racetrack;

public class Car {
    private int id;
    private int raceTime;
    private ArrayStack pathMemory; // Geçtiği yolları hatırlaması için Stack, O(1) zmaan için
    private boolean isFinished;
    private boolean isDnf;

    public Car(int id, int maxPathSize) {
        this.id = id;
        this.raceTime = 0;
        this.pathMemory = new ArrayStack(maxPathSize);
        this.isFinished = false;
        this.isDnf = false;
        pathMemory.push(0);
    }

    // Gereksinim: Stack yapısı ile geçmiş takibi burada yapılır.
    public void driveTo(int nextCheckpointId, int distance) {
        this.raceTime += distance;
        pathMemory.push(nextCheckpointId);
    }

    public int getId() {
        return id;
    }

    public int getRaceTime() {
        return raceTime;
    }

    public ArrayStack getPathMemory() {
        return pathMemory;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setDnf(boolean dnf) {
        isDnf = dnf;
    }

    public boolean isDnf() {
        return isDnf;
    }
}