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
    private final HashTable<V, ArrayList<Edge<V>>> neighbours = new HashTable<>();

    /** Ignore if it already exists. */
    public void addVertex(V vertex) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Two-way: add to both lists. */
    public void addEdge(V a, V b, double weight) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Empty list if unknown. */
    public ArrayList<Edge<V>> getNeighbours(V vertex) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean hasVertex(V vertex) {
        throw new UnsupportedOperationException("TODO");
    }

    public ArrayList<V> getVertices() {
        throw new UnsupportedOperationException("TODO");
    }
}
