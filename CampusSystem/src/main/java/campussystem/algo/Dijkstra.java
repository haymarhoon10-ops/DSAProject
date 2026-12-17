package campussystem.algo;

import campussystem.ds.Graph;
import campussystem.ds.HashTable;
import campussystem.ds.MinHeap;
import java.util.ArrayList;

/** Shortest path by distance. Weights must not be negative. */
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
        PathResult<V> noRoute = new PathResult<>(new ArrayList<>(), Double.POSITIVE_INFINITY);
        if (!graph.hasVertex(start) || !graph.hasVertex(end)) {
            return noRoute;
        }
        HashTable<V, Double> dist = new HashTable<>();
        HashTable<V, V> parent = new HashTable<>();
        HashTable<V, Boolean> settled = new HashTable<>();
        MinHeap<Entry<V>> heap = new MinHeap<>();
        for (V v : graph.getVertices()) {
            dist.put(v, Double.POSITIVE_INFINITY);
        }
        dist.put(start, 0.0);
        heap.insert(new Entry<>(start, 0.0));

        while (!heap.isEmpty()) {
            V u = heap.removeMin().vertex;
            if (settled.containsKey(u)) {
                continue; // old entry, a shorter one was used
            }
            settled.put(u, true);
            if (u.equals(end)) {
                return new PathResult<>(PathResult.buildPath(parent, end), dist.get(end));
            }
            for (Graph.Edge<V> edge : graph.neighbours(u)) {
                V v = edge.getTo();
                double newDist = dist.get(u) + edge.getWeight();
                if (newDist < dist.get(v)) { // relax
                    dist.put(v, newDist);
                    parent.put(v, u);
                    heap.insert(new Entry<>(v, newDist));
                }
            }
        }
        return noRoute;
    }
}
