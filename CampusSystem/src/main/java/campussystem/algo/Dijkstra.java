package campussystem.algo;

import campussystem.ds.Graph;

/** Shortest path by distance. */
public class Dijkstra {

    /** Heap item: vertex and its distance from the start. */
    private static class Entry<V> implements Comparable<Entry<V>> {
        final V vertex;
        final double distance;

        Entry(V vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Entry<V> other) {
            return Double.compare(distance, other.distance);
        }
    }

    /** Empty path if no route. O((V + E) log V) */
    public static <V> PathResult<V> shortestPath(Graph<V> graph, V start, V end) {
        throw new UnsupportedOperationException("TODO");
    }
}
