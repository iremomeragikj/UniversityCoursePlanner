import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.Topological;

import java.util.ArrayList;
import java.util.List;

public class AlgorithmComparison {

    // DFS-based topological sorting
    public static List<Integer> dfsSort(Digraph graph) {

        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }

        Topological topological = new Topological(graph);

        if (!topological.hasOrder()) {
            throw new IllegalStateException("Circular prerequisites detected!");
        }

        List<Integer> order = new ArrayList<>();

        for (int vertex : topological.order()) {
            order.add(vertex);
        }
        return order;
    }


    // Create a graph containing the first N courses
    private static Digraph createSubgraph(
            Digraph originalGraph, int size) {

        Digraph subgraph = new Digraph(size);

        for (int vertex = 0; vertex < size; vertex++) {
            for (int neighbor : originalGraph.adj(vertex)) {
                if (neighbor < size) {
                    subgraph.addEdge(vertex, neighbor);
                }
            }
        }
        return subgraph;
    }

    // Compare algorithms using different graph sizes
    public static void compareAlgorithms(Digraph graph) {

        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }

        int[] sizes = {5, 10, 15, 20, 25};
        int repetitions = 5000;
        int warmup = 1000;
        int trials = 7;

        System.out.println("\n==============================================");
        System.out.println("     MULTI-SIZE ALGORITHM PERFORMANCE");
        System.out.println("==============================================");

        System.out.printf(
                "%-10s %-10s %-18s %-18s%n",
                "Vertices", "Edges", "Kahn (ns)", "DFS (ns)"
        );

        System.out.println(
                "--------------------------------------------------------------"
        );

        for (int size : sizes) {
            if (size > graph.V()) {
                continue;
            }
            Digraph testGraph = createSubgraph(graph, size);

            long kahnTotal = 0;
            long dfsTotal = 0;

            // JVM warm-up
            for (int i = 0; i < warmup; i++) {
                KahnAlgorithm.sort(testGraph, size);
                dfsSort(testGraph);
            }

            // Multiple measurement trials
            for (int trial = 0; trial < trials; trial++) {
                long start;
                long end;
                // Alternate measurement order to reduce bias
                if (trial % 2 == 0) {
                    start = System.nanoTime();
                    for (int i = 0; i < repetitions; i++) {
                        KahnAlgorithm.sort(testGraph, size);
                    }
                    end = System.nanoTime();
                    kahnTotal += end - start;

                    start = System.nanoTime();

                    for (int i = 0; i < repetitions; i++) {
                        dfsSort(testGraph);
                    }

                    end = System.nanoTime();
                    dfsTotal += end - start;

                } else {
                    start = System.nanoTime();
                    for (int i = 0; i < repetitions; i++) {
                        dfsSort(testGraph);
                    }
                    end = System.nanoTime();
                    dfsTotal += end - start;

                    start = System.nanoTime();
                    for (int i = 0; i < repetitions; i++) {
                        KahnAlgorithm.sort(testGraph, size);
                    }
                    end = System.nanoTime();
                    kahnTotal += end - start;
                }
            }

            double totalRuns = (double) trials * repetitions;
            double kahnAverage = kahnTotal / totalRuns;
            double dfsAverage = dfsTotal / totalRuns;

            System.out.printf(
                    "%-10d %-10d %-18.2f %-18.2f%n",
                    size,
                    testGraph.E(),
                    kahnAverage,
                    dfsAverage
            );
        }
        System.out.println("--------------------------------------------------------------");
        System.out.println("\nTHEORETICAL COMPLEXITY");
        System.out.println("Kahn's Algorithm: O(V + E) time, O(V) space");
        System.out.println("DFS Algorithm: O(V + E) time, O(V) space");
        System.out.println("\nBenchmark completed.");
    }
}
