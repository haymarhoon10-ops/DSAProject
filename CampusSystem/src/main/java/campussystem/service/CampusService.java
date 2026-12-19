package campussystem.service;

import campussystem.algo.BFS;
import campussystem.algo.Dijkstra;
import campussystem.algo.PathResult;
import campussystem.ds.BST;
import campussystem.ds.Graph;
import campussystem.ds.HashTable;
import campussystem.ds.MinHeap;
import campussystem.ds.Queue;
import campussystem.ds.Stack;
import campussystem.model.Booking;
import campussystem.model.BookingPriority;
import campussystem.model.BookingStatus;
import campussystem.model.Building;
import campussystem.model.Pathway;
import campussystem.model.Room;
import campussystem.model.Request;
import campussystem.model.RoomType;
import campussystem.model.Student;
import java.util.ArrayList;

/** Builds the data structures from DataLoader and runs the features. The menu calls this class. */
public class CampusService {

    private final Graph<Building> campusMap = new Graph<>();
    private final Stack<String> routeHistory = new Stack<>();
    private final HashTable<String, Room> roomsById = new HashTable<>();
    private final BST<RoomType, ArrayList<Room>> roomsByType = new BST<>();
    private final Queue<Request> pendingRequests = new Queue<>();
    private final HashTable<String, MinHeap<Request>> waitingLists = new HashTable<>(); // room ID -> waiting list
    private final HashTable<String, Booking> activeBookings = new HashTable<>();      // room ID -> current booking
    private int requestCounter = 0;
    private int bookingCounter = 0;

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
    // ---------- Booking ----------

    /** Adds a request to the back of the queue (first come, first served). O(1) */
    public Request submitRequest(Student student, Room room, BookingPriority priority) {
        requestCounter++;
        Request request = new Request(requestCounter, student, room, priority, requestCounter);
        pendingRequests.enqueue(request);
        return request;
    }

    public int pendingCount() {
        return pendingRequests.size();
    }

    /**
     * Takes the oldest request. If its room is free, the room is booked (CONFIRMED).
     * If the room is full, the request joins that room's waiting list (WAITING).
     * Returns null if there are no requests.
     */
    public Booking processNextRequest() {
        Request request = pendingRequests.dequeue();
        if (request == null) {
            return null;
        }
        Room room = request.getRoom();
        if (room.isAvailable()) {
            return confirm(request);
        }
        waitingListOf(room).insert(request);
        return new Booking("-", request, BookingStatus.WAITING); // no booking ID until confirmed
    }

    /**
     * Cancels the booking of a full room. The highest-priority person waiting gets the room.
     * Returns that new booking, or null if nobody was waiting (the room becomes available).
     */
    public Booking cancelBooking(Room room) {
        Booking old = activeBookings.remove(room.getRoomId());
        if (old != null) {
            old.setStatus(BookingStatus.CANCELLED);
        }
        Request next = waitingListOf(room).removeMin();
        if (next == null) {
            room.setAvailable(true);
            return null;
        }
        return confirm(next);
    }

    /** The waiting list of a room, best priority first. */
    public ArrayList<Request> waitingList(Room room) {
        return waitingListOf(room).toSortedList();
    }

    private Booking confirm(Request request) {
        Room room = request.getRoom();
        room.setAvailable(false);
        room.incrementPopularity();
        Booking booking = new Booking(nextBookingId(), request, BookingStatus.CONFIRMED);
        activeBookings.put(room.getRoomId(), booking);
        return booking;
    }

    /** Gets the room's waiting list, creating an empty one the first time. */
    private MinHeap<Request> waitingListOf(Room room) {
        MinHeap<Request> heap = waitingLists.get(room.getRoomId());
        if (heap == null) {
            heap = new MinHeap<>();
            waitingLists.put(room.getRoomId(), heap);
        }
        return heap;
    }

    private String nextBookingId() {
        bookingCounter++;
        return "BK" + bookingCounter;
    }
}
