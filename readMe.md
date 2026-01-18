Race of Random - Data Structures Simulation

Hello. This is my term project for the Data Structures course.

It is a text-based racing simulation where cars navigate through a graph-based racetrack. The core challenge was to manage stochastic (random) movements while strictly adhering to algorithmic rules imposed by different checkpoints using **Custom Data Structures**.


Project Objective

To simulate a race environment where:
- **Graph Theory:** The track is represented as a directed graph (Checkpoints = Nodes, Roads = Edges).
- **Custom Data Structures:** Each checkpoint manages car traffic using a specific rule (Stack, Queue, or Heap) implemented from scratch.
- **Pathfinding Validation:** A cheat-check mechanism ensures valid movements using **DFS (Depth First Search)**.


Key Features

- **Dynamic Checkpoint Rules:**
    - **Priority Checkpoint (MaxHeap):** Allows cars with higher priority (or specific ID rules) to pass first.
    - **FIFO Checkpoint (Queue):** First come, first served logic using a Linked List Queue.
    - **LIFO Checkpoint (Stack):** Last in, first out logic using an Array Stack.
- **Simulation Mechanics:**
    - Cars make decisions in constant time based on available roads.
    - Includes special nodes: **Start Line**, **Pit Stop** (Elimination), and **Finish Line**.
- **Cheat Check:** An integrated `DFS` algorithm allows the user to verify if a valid path exists between any two points on the map.


Tech Stack & Structures

- **Language:** Java
- **Graph Storage:** Adjacency List (using LinkedList).
- **Custom Structures:**
    - 'MaxHeap' (Priority Queue implementation)
    - 'ArrayStack' (Stack implementation)
    - 'LinkedListQueue' (Queue implementation)
- **Algorithms:** Depth First Search (DFS), Stochastic Simulation.


Project Structure

- `Main.java`: Runs the simulation loop, handles user input, and manages the game state.
- `RaceGraph.java`: Parses the `racetrack.txt` and constructs the graph.
- `Checkpoint.java`: Represents nodes. Decides which data structure (Heap/Stack/Queue) to use for traffic control.
- `Car.java`: Represents the agents. Keeps track of its own path history using a Stack.
- **Custom DS Classes:** `MaxHeap.java`, `ArrayStack.java`, `LinkedListQueue.java`.


How to Run

1.  Clone this repository.
2.  Ensure `racetrack.txt` is present in the project root directory.
3.  Compile and run `Main.java`.
4.  Enter the number of cars ('N') when prompted to start the simulation.

---
*This project demonstrates the practical application of abstract data structures in a simulation environment.*