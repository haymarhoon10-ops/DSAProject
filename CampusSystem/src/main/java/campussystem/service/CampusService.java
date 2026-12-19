package campussystem.service;

import campussystem.algo.BFS;
import campussystem.algo.Dijkstra;
import campussystem.algo.PathResult;
import campussystem.ds.BST;
import campussystem.ds.Graph;
import campussystem.ds.HashTable;
import campussystem.ds.Stack;
import campussystem.model.Building;
import campussystem.model.Pathway;
import campussystem.model.Room;
import campussystem.model.RoomType;
import java.util.ArrayList;

/** Builds the data structures from DataLoader and runs the features. The menu calls this class. */
public class CampusService {

    private final Graph<Building> campusMap = new Graph<>();
    private final Stack<String> routeHistory = new Stack<>();
    private final HashTable<String, Room> roomsById = new HashTable<>();
    private final BST<RoomType, ArrayList<Room>> roomsByType = new BST<>();

    public CampusService(DataLoader data) {
        for (Building building : data.getBuildings()) {
            campusMap.addVertex(building);
        }
        for (Pathway pathway : data.getPathways()) {
            campusMap.addEdge(pathway.getFrom(), pathway.getTo(), pathway.getDistance());
        }
        for (Room room : data.getRooms()) {
            roomsById.put(room.getRoomId(), room);
            if (!roomsByType.contains(room.getType())) {
                roomsByType.insert(room.getType(), new ArrayList<>());
            }
            roomsByType.search(room.getType()).add(room);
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
    // ---------- Rooms ----------

    /** Finds a room by its ID (hash table), or null. O(1) average */
    public Room findRoom(String roomId) {
        return roomsById.get(roomId);
    }

    /** All rooms of one type (BST), or an empty list. O(log n) average */
    public ArrayList<Room> roomsOfType(RoomType type) {
        ArrayList<Room> rooms = roomsByType.search(type);
        if (rooms == null) {
            return new ArrayList<>();
        }
        return rooms;
    }
}
