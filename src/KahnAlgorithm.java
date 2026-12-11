import edu.princeton.cs.algs4.Digraph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class KahnAlgorithm {
    // Performs Kahn's topological sorting algorithm
    public static List<Integer> sort(Digraph graph, int vertexCount){
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }

        if (vertexCount < 0 || vertexCount > graph.V()) {
            throw new IllegalArgumentException("Invalid number of vertices.");
        }
        // Store the in-degree of each vertex
        int[] inDegree = new int[vertexCount];

        // Calculate in-degree
        for (int v = 0; v < vertexCount; v++) {
            for (int neighbor : graph.adj(v)) {
                inDegree[neighbor]++;
            }
        }
        // Queue stores courses with no prerequisites
        Deque<Integer> queue = new ArrayDeque<>();

        for (int v = 0; v < vertexCount; v++) {
            if (inDegree[v] == 0) {
                queue.addLast(v);
            }
        }
        // Store the final course order
        List<Integer> order = new ArrayList<>();

        // Process courses
        while (!queue.isEmpty()) {
            int current = queue.removeFirst();
            order.add(current);
            // Process courses that depend on current
            for (int neighbor : graph.adj(current)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.addLast(neighbor);
                }
            }
        }
        // Check for circular prerequisites
        if (order.size() != vertexCount) {
            throw new IllegalStateException(
                    "Circular prerequisites detected! "
                            + "A valid course order does not exist.");
        }
        return order;
    }
}
