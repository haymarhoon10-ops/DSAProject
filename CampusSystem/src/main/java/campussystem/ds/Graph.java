package campussystem.ds;

import java.util.ArrayList;

/** Undirected weighted graph (adjacency list). For the campus map and course clashes. */
public class Graph<V> {

    public static class Edge<V> {
        private final V to;
        private final double weight;

        public Edge(V to, double weight) {
            this.to = to;
            this.weight = weight;
        }

        public V getTo() { return to; }
        public double getWeight() { return weight; }
    }

    private final ArrayList<V> vertices = new ArrayList<>();
    private final HashTable<V, ArrayList<Edge<V>>> adj = new HashTable<>();

    /** Ignored if it already exists. O(1) average */
    public void addVertex(V v) {
        if (!hasVertex(v)) {
            vertices.add(v);
            adj.put(v, new ArrayList<>());
        }
    }

    /** Two-way: added to both lists. Duplicates are ignored. O(deg(u)) */
    public void addEdge(V u, V v, double weight) {
        addVertex(u);
        addVertex(v);
        if (!hasEdge(u, v)) {
            adj.get(u).add(new Edge<>(v, weight));
            adj.get(v).add(new Edge<>(u, weight));
        }
    }

    /** A copy of the list, empty if unknown. O(deg(v)) */
    public ArrayList<Edge<V>> neighbours(V v) {
        if (!hasVertex(v)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(adj.get(v));
    }

    public boolean hasVertex(V v) {
        return adj.containsKey(v);
    }

    /** O(deg(u)) */
    public boolean hasEdge(V u, V v) {
        for (Edge<V> edge : neighbours(u)) {
            if (edge.getTo().equals(v)) {
                return true;
            }
        }
        return false;
    }

    /** A copy of the list. O(V) */
    public ArrayList<V> getVertices() {
        return new ArrayList<>(vertices);
    }
}
