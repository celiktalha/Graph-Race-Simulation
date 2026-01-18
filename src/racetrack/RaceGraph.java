package racetrack;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

public class RaceGraph {
    private int numCheckpoints;
    private int numRoads;
    private LinkedList<Road>[] adj;
    // casting yapmadan (O(1)) erişmesi gerekiyor

    public RaceGraph(String fileName) {
        try {
            File file = new File(fileName);
            Scanner sc = new Scanner(file);

            if (sc.hasNextInt()) {
                this.numCheckpoints = sc.nextInt();
                this.numRoads = sc.nextInt();
                adj = new LinkedList[numCheckpoints];
                for (int i = 0; i < numCheckpoints; i++) {
                    adj[i] = new LinkedList<>();
                }

                while (sc.hasNextInt()) {
                    int source = sc.nextInt();
                    int destination = sc.nextInt();
                    int distance = sc.nextInt();
                    addEdge(source, destination, distance);
                }
            }
            sc.close();
            System.out.println("Racetrack loaded. Points: " + numCheckpoints + ", Roads: " + numRoads);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found -> " + fileName);
        }
    }

    public void addEdge(int u, int v, int weight) {
        Road newRoad = new Road(v, weight);
        adj[u].add(newRoad);
    }

    public LinkedList<Road> getOutgoingRoads(int checkpointId) {
        return adj[checkpointId];
    }

    public int getNumCheckpoints() {
        return numCheckpoints;
    }
}