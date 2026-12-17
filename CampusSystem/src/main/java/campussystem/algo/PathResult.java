package campussystem.algo;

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
}
