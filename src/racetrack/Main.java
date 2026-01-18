package racetrack;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        RaceGraph graph = new RaceGraph("racetrack.txt");
        if (graph.getNumCheckpoints() == 0) return;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of cars (N): ");
        int N = scanner.nextInt();

        Car[] cars = new Car[N + 1]; // 1-based index (Araba 1..N)
        Checkpoint[] checkpoints = new Checkpoint[graph.getNumCheckpoints()];

        for (int i = 0; i < checkpoints.length; i++) {
            checkpoints[i] = new Checkpoint(i, N * 2); // *N tane araba var hepsi kuyrukta olsa 2 katı yeterli.
        }

        System.out.println("\t \t RACE STARTED \n");
        for (int i = 1; i <= N; i++) {
            cars[i] = new Car(i, N * 2); // *araba sayısının iki katı kadar geçmiş tutmak için.
            checkpoints[0].addCar(i);
            System.out.println("Car " + i + " is ready at Start Line - CP 0");
        }
        int finishedCount = 0;
        int eliminatedCount = 0;

        while (finishedCount + eliminatedCount < N) {
            boolean anyAction = false;
            for (int cpId = 0; cpId < checkpoints.length; cpId++) {
                if (cpId == 10 || cpId == 15) continue;

                if (!checkpoints[cpId].isEmpty()) {
                    int carId = checkpoints[cpId].outNextCar();
                    Car car = cars[carId];
                    LinkedList<Road> roads = graph.getOutgoingRoads(cpId);

                    if (roads.isEmpty()) {
                        System.out.println("Car " + carId + " stuck at CP " + cpId + " There is no roads.");
                        continue;
                    }

                    int randomIdx = (int) (Math.random() * roads.size());
                    Road selectedRoad = roads.get(randomIdx);
                    car.driveTo(selectedRoad.getDestination(), selectedRoad.getDistance());
                    int dest = selectedRoad.getDestination();
                    System.out.println("Car " + carId + " moved from CP " + cpId + " -> CP " + dest + " (Dist: " + selectedRoad.getDistance() + ")");
                    anyAction = true;

                    if (dest == 10) {
                        System.out.println("Car " + carId + " fell into the PIT at CP 10 that is eliminated.");
                        car.setDnf(true);
                        eliminatedCount++;
                    }
                    else if (dest == 15) {
                        System.out.println("Car " + carId + " reached the FINISH LINE at CP 15 that is finished.");
                        car.setFinished(true);
                        finishedCount++;
                    }
                    else {
                        checkpoints[dest].addCar(carId);
                    }
                }
            }

            if (!anyAction && (finishedCount + eliminatedCount < N)) {
                break;
            }
        }

        // Leaderboard
        System.out.println("\n \t LEADERBOARD:");
        // Bitirenleri yazdır
        for (int i = 1; i <= N; i++) {
            if (cars[i].isFinished()) {
                System.out.println("Car " + i + ": FINISHED in " + cars[i].getRaceTime() + " units time.");
            }
        }
        // Elenenleri yazdır
        for (int i = 1; i <= N; i++) {
            if (cars[i].isDnf()) {
                System.out.println("Car " + i + ": DNF");
            }
        }

        // Cheat Check
        System.out.println("\n\t CHEAT CHECK (Path Verification)");
        System.out.print("Enter Start Checkpoint: ");
        int u = scanner.nextInt();
        System.out.print("Enter End Checkpoint: ");
        int v = scanner.nextInt();

        if (hasPathDFS(graph, u, v, new boolean[graph.getNumCheckpoints()])) {
            System.out.println("Result: YES, there is a valid path from " + u + " to " + v + ".");
        } else {
            System.out.println("Result: NO, path not found!");
        }

        scanner.close();
    }

    // Recursive olarak yolları gezer.
    public static boolean hasPathDFS(RaceGraph g, int current, int target, boolean[] visited) {
        if (current == target) return true;
        visited[current] = true;

        LinkedList<Road> roads = g.getOutgoingRoads(current);
        for (int i = 0; i < roads.size(); i++) {
            Road r = roads.get(i);
            if (!visited[r.getDestination()]) {
                if (hasPathDFS(g, r.getDestination(), target, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
}