package campussystem.algo;

import campussystem.ds.Graph;
import campussystem.ds.HashTable;
import java.util.ArrayList;

/** Depth-first search. */
public class DFS {

    /** Visit order from start, going deep first. O(V + E) */
    public static <V> ArrayList<V> dfs(Graph<V> graph, V start) {
        ArrayList<V> order = new ArrayList<>();
        if (graph.hasVertex(start)) {
            dfs(graph, start, new HashTable<>(), order);
        }
        return order;
    }

    private static <V> void dfs(Graph<V> graph, V u, HashTable<V, Boolean> visited, ArrayList<V> order) {
        visited.put(u, true);
        order.add(u);
        for (Graph.Edge<V> edge : graph.neighbours(u)) {
            if (!visited.containsKey(edge.getTo())) {
                dfs(graph, edge.getTo(), visited, order); // go deeper
            }
        }
    }

    /** Groups of connected vertices (clashing courses). O(V + E) */
    public static <V> ArrayList<ArrayList<V>> connectedGroups(Graph<V> graph) {
        ArrayList<ArrayList<V>> groups = new ArrayList<>();
        HashTable<V, Boolean> visited = new HashTable<>();
        for (V v : graph.getVertices()) {
            if (!visited.containsKey(v)) { // each new start = one group
                ArrayList<V> group = new ArrayList<>();
                dfs(graph, v, visited, group);
                groups.add(group);
            }
        }
        return groups;
    }
}
