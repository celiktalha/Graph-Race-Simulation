package racetrack;

public class Road {
    private int destination;
    private int distance;

    public Road(int destination, int distance) {
        this.destination = destination;
        this.distance = distance;
    }

    public int getDestination() {
        return destination;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return "-> " + destination + " (" + distance + "km)";
    }
}