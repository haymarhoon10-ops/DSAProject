package campussystem.service;

import campussystem.algo.BFS;
import campussystem.algo.Dijkstra;
import campussystem.algo.PathResult;
import campussystem.ds.Graph;
import campussystem.ds.Stack;
import campussystem.model.Building;
import campussystem.model.Pathway;
import java.util.ArrayList;

/** Builds the data structures from DataLoader and runs the features. The menu calls this class. */
public class CampusService {

    private final Graph<Building> campusMap = new Graph<>();
    private final Stack<String> routeHistory = new Stack<>();

    public CampusService(DataLoader data) {
        for (Building building : data.getBuildings()) {
            campusMap.addVertex(building);
        }
        for (Pathway pathway : data.getPathways()) {
            campusMap.addEdge(pathway.getFrom(), pathway.getTo(), pathway.getDistance());
        }
    }

    // ---------- Navigation ----------

    /** Shortest route by distance (Dijkstra). */
    public PathResult<Building> shortestRoute(Building from, Building to) {
        return Dijkstra.shortestPath(campusMap, from, to);
    }

    /** Route with the fewest walkways (BFS). */
    public ArrayList<Building> fewestStops(Building from, Building to) {
        return BFS.fewestStops(campusMap, from, to);
    }

    /** Total metres along a route. */
    public double routeDistance(ArrayList<Building> route) {
        double total = 0;
        for (int i = 0; i < route.size() - 1; i++) {
            for (Graph.Edge<Building> edge : campusMap.neighbours(route.get(i))) {
                if (edge.getTo().equals(route.get(i + 1))) {
                    total += edge.getWeight();
                }
            }
        }
        return total;
    }

    /** Saves a route on top of the history. */
    public void saveRoute(String route) {
        routeHistory.push(route);
    }

    /** Removes the current route and returns the one before it, or null if there is none. */
    public String previousRoute() {
        if (routeHistory.size() < 2) {
            return null;
        }
        routeHistory.pop();
        return routeHistory.peek();
    }
}
