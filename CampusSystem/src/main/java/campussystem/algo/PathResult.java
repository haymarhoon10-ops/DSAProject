package campussystem.algo;

import campussystem.ds.HashTable;
import campussystem.ds.Stack;
import java.util.ArrayList;

/** A route and its total distance. */
public class PathResult<V> {

    private final ArrayList<V> path;
    private final double distance;

    public PathResult(ArrayList<V> path, double distance) {
        this.path = path;
        this.distance = distance;
    }

    public ArrayList<V> getPath() { return path; }
    public double getDistance() { return distance; }
    public boolean isFound() { return !path.isEmpty(); }

    /** Follow parents back from end. The stack reverses the order. */
    static <V> ArrayList<V> buildPath(HashTable<V, V> parent, V end) {
        Stack<V> stack = new Stack<>();
        V current = end;
        while (current != null) {
            stack.push(current);
            current = parent.get(current);
        }
        ArrayList<V> path = new ArrayList<>();
        while (!stack.isEmpty()) {
            path.add(stack.pop());
        }
        return path;
    }
}
