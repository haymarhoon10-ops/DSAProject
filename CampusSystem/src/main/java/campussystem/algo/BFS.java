package campussystem.algo;

import campussystem.ds.Graph;
import campussystem.ds.HashTable;
import campussystem.ds.Queue;
import java.util.ArrayList;

/** Breadth-first search. */
public class BFS {

    /** Visit order from start, level by level. O(V + E) */
    public static <V> ArrayList<V> bfs(Graph<V> graph, V start) {
        ArrayList<V> order = new ArrayList<>();
        if (!graph.hasVertex(start)) {
            return order;
        }
        HashTable<V, Boolean> visited = new HashTable<>();
        Queue<V> queue = new Queue<>();
        visited.put(start, true);
        queue.enqueue(start);
        while (!queue.isEmpty()) {
            V u = queue.dequeue();
            order.add(u);
            for (Graph.Edge<V> edge : graph.neighbours(u)) {
                V w = edge.getTo();
                if (!visited.containsKey(w)) {
                    visited.put(w, true); // mark when added
                    queue.enqueue(w);
                }
            }
        }
        return order;
    }

    /** Route with fewest stops, empty if none. O(V + E) */
    public static <V> ArrayList<V> fewestStops(Graph<V> graph, V start, V end) {
        if (!graph.hasVertex(start) || !graph.hasVertex(end)) {
            return new ArrayList<>();
        }
        HashTable<V, Boolean> visited = new HashTable<>();
        HashTable<V, V> parent = new HashTable<>();
        Queue<V> queue = new Queue<>();
        visited.put(start, true);
        queue.enqueue(start);
        while (!queue.isEmpty()) {
            V u = queue.dequeue();
            if (u.equals(end)) {
                return PathResult.buildPath(parent, end);
            }
            for (Graph.Edge<V> edge : graph.neighbours(u)) {
                V w = edge.getTo();
                if (!visited.containsKey(w)) {
                    visited.put(w, true);
                    parent.put(w, u);
                    queue.enqueue(w);
                }
            }
        }
        return new ArrayList<>();
    }
}
