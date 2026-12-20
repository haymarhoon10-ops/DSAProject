package campussystem.ui;

import campussystem.algo.PathResult;
import campussystem.algo.SearchResult;
import campussystem.ds.Graph;
import campussystem.model.Booking;
import campussystem.model.BookingPriority;
import campussystem.model.BookingStatus;
import campussystem.model.Building;
import campussystem.model.Course;
import campussystem.model.Request;
import campussystem.model.Room;
import campussystem.model.RoomType;
import campussystem.model.Student;
import campussystem.model.TimeSlot;
import campussystem.service.CampusService;
import campussystem.service.DataLoader;
import java.util.ArrayList;

/**
 * The console menu: one option for each system feature.
 * It only reads input and shows results. The real work belongs in ds, algo and service.
 */
public class MainMenu {

    private static final String LINE = "----------------------------------------";
    private static final String DOUBLE_LINE = "========================================";

    private final DataLoader data;
    private final CampusService service;
    private final ConsoleInput input = new ConsoleInput();

    public MainMenu(DataLoader data) {
        this.data = data;
        this.service = new CampusService(data);
    }

    /** Shows the main menu until the user chooses Exit. */
    public void start() {
        while (true) {
            System.out.println();
            System.out.println(DOUBLE_LINE);
            System.out.println("   SMART CAMPUS - Bahrain Polytechnic");
            System.out.println(DOUBLE_LINE);
            System.out.println(" 1. Campus Navigation");
            System.out.println(" 2. Find a Room");
            System.out.println(" 3. Room Booking");
            System.out.println(" 4. Timetable Checker");
            System.out.println(" 5. Search and Sort Rooms");
            System.out.println(" 0. Exit");
            System.out.println(LINE);

            switch (input.readChoice(5)) {
                case 1: navigationMenu(); break;
                case 2: findRoomMenu(); break;
                case 3: bookingMenu(); break;
                case 4: timetableMenu(); break;
                case 5: searchSortMenu(); break;
                default:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }

    // ---------- Submenus ----------

    private void navigationMenu() {
        while (true) {
            int choice = showSubmenu("Campus Navigation",
                    "Shortest route", "Route with fewest stops", "Back to previous route");
            switch (choice) {
                case 1: shortestRoute(); break;
                case 2: fewestStops(); break;
                case 3: previousRoute(); break;
                default: return;
            }
            input.pause();
        }
    }

    private void findRoomMenu() {
        while (true) {
            int choice = showSubmenu("Find a Room", "By room ID", "Browse by type");
            switch (choice) {
                case 1: findRoomById(); break;
                case 2: browseByType(); break;
                default: return;
            }
            input.pause();
        }
    }

    private void bookingMenu() {
        while (true) {
            int choice = showSubmenu("Room Booking", "Submit a request", "Process next request",
                    "Cancel a booking", "View a room's waiting list");
            switch (choice) {
                case 1: submitRequest(); break;
                case 2: processNextRequest(); break;
                case 3: cancelBooking(); break;
                case 4: viewWaitingList(); break;
                default: return;
            }
            input.pause();
        }
    }

    private void timetableMenu() {
        while (true) {
            int choice = showSubmenu("Timetable Checker", "Enter courses and check clashes");
            switch (choice) {
                case 1: checkClashes(); break;
                default: return;
            }
            input.pause();
        }
    }

    private void searchSortMenu() {
        while (true) {
            int choice = showSubmenu("Search and Sort Rooms", "Sort by capacity", "Sort by availability",
                    "Sort by popularity", "Search by ID: linear vs binary");
            switch (choice) {
                case 1: showRooms("Rooms by Capacity (smallest first)", service.sortByCapacity()); break;
                case 2: showRooms("Rooms by Availability (available first)", service.sortByAvailability()); break;
                case 3: showRooms("Rooms by Popularity (most popular first)", service.sortByPopularity()); break;
                case 4: compareSearches(); break;
                default: return;
            }
            input.pause();
        }
    }

    // ---------- Navigation actions ----------

    private void shortestRoute() {
        System.out.println("\n--- Shortest Route ---");
        Building from = readBuilding("From");
        if (from == null) {
            return;
        }
        Building to = readBuilding("To  ");
        if (to == null) {
            return;
        }

        PathResult<Building> result = service.shortestRoute(from, to);
        if (!result.isFound()) {
            System.out.println("\nNo route from " + from.getId() + " to " + to.getId() + ".");
            return;
        }
        String route = "Shortest: " + routeText(result.getPath()) + " (" + (int) result.getDistance() + " m)";
        service.saveRoute(route);
        System.out.println("\nRoute:    " + routeText(result.getPath()));
        System.out.println("Distance: " + (int) result.getDistance() + " m");
    }

    private void fewestStops() {
        System.out.println("\n--- Route With Fewest Stops ---");
        Building from = readBuilding("From");
        if (from == null) {
            return;
        }
        Building to = readBuilding("To  ");
        if (to == null) {
            return;
        }

        ArrayList<Building> path = service.fewestStops(from, to);
        if (path.isEmpty()) {
            System.out.println("\nNo route from " + from.getId() + " to " + to.getId() + ".");
            return;
        }
        int stops = path.size() - 1;
        int distance = (int) service.routeDistance(path);
        String route = "Fewest stops: " + routeText(path) + " (walkways: " + stops + ", " + distance + " m)";
        service.saveRoute(route);
        System.out.println("\nRoute:    " + routeText(path));
        System.out.println("Walkways: " + stops);
        System.out.println("Distance: " + distance + " m");
    }

    private void previousRoute() {
        System.out.println("\n--- Previous Route ---");
        String route = service.previousRoute();
        if (route == null) {
            System.out.println("There is no previous route.");
        } else {
            System.out.println(route);
        }
    }

    /** Turns a list of buildings into "G1 -> B11 -> B19". */
    private String routeText(ArrayList<Building> path) {
        String text = "";
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                text += " -> ";
            }
            text += path.get(i).getId();
        }
        return text;
    }

    // ---------- Room actions ----------

    private void findRoomById() {
        System.out.println("\n--- Find a Room by ID ---");
        String roomId = input.readText("Room ID (e.g. B5-003, Enter = back): ").toUpperCase();
        if (roomId.isEmpty()) {
            return;
        }
        Room room = service.findRoom(roomId);
        if (room == null) {
            System.out.println("Room \"" + roomId + "\" was not found.");
            return;
        }
        System.out.println("\nRoom:       " + room.getRoomId());
        System.out.println("Building:   " + room.getBuilding().getName());
        System.out.println("Type:       " + room.getType());
        System.out.println("Capacity:   " + room.getCapacity());
        System.out.println("Status:     " + (room.isAvailable() ? "Available" : "Full"));
        System.out.println("Popularity: " + room.getPopularity());
    }

    private void browseByType() {
        System.out.println("\n--- Browse Rooms by Type ---");
        System.out.println(" 1. Labs");
        System.out.println(" 2. Classrooms");
        System.out.println(" 3. Study rooms");
        System.out.println(" 0. Back");
        int choice = input.readChoice(3);
        if (choice == 0) {
            return;
        }
        RoomType type = RoomType.LAB;
        if (choice == 2) {
            type = RoomType.CLASSROOM;
        } else if (choice == 3) {
            type = RoomType.STUDY_ROOM;
        }

        ArrayList<Room> rooms = service.roomsOfType(type);
        if (rooms.isEmpty()) {
            System.out.println("\nThere are no rooms of this type.");
            return;
        }
        System.out.println();
        for (Room room : rooms) {
            System.out.println("  " + room);
        }
        System.out.println("Total: " + rooms.size() + " rooms");
    }

    // ---------- Booking actions ----------

    private void submitRequest() {
        System.out.println("\n--- Submit a Booking Request ---");
        String studentId = readNonEmpty("Student ID: ");
        String name = readNonEmpty("Student name: ");
        Room room = readRoom();
        if (room == null) {
            return;
        }

        System.out.println("Priority:");
        System.out.println(" 1. Exam");
        System.out.println(" 2. Lecture");
        System.out.println(" 3. Study group");
        System.out.println(" 0. Cancel");
        int choice = input.readChoice(3);
        if (choice == 0) {
            return;
        }
        BookingPriority priority = BookingPriority.EXAM;
        if (choice == 2) {
            priority = BookingPriority.LECTURE;
        } else if (choice == 3) {
            priority = BookingPriority.STUDY_GROUP;
        }

        Request request = service.submitRequest(new Student(studentId, name), room, priority);
        System.out.println("\n" + request + " added to the queue.");
        System.out.println("Requests waiting to be processed: " + service.pendingCount());
    }

    private void processNextRequest() {
        System.out.println("\n--- Process Next Request ---");
        Booking booking = service.processNextRequest();
        if (booking == null) {
            System.out.println("There are no requests in the queue.");
            return;
        }
        Request request = booking.getRequest();
        String roomId = request.getRoom().getRoomId();
        System.out.println(request);
        if (booking.getStatus() == BookingStatus.CONFIRMED) {
            System.out.println("Confirmed: " + roomId + " is booked (booking " + booking.getBookingId() + ").");
        } else {
            int position = service.waitingList(request.getRoom()).indexOf(request) + 1;
            System.out.println(roomId + " is full, so the request joined its waiting list (position " + position + ").");
        }
        System.out.println("Requests left in the queue: " + service.pendingCount());
    }

    private void cancelBooking() {
        System.out.println("\n--- Cancel a Booking ---");
        Room room = readRoom();
        if (room == null) {
            return;
        }
        if (room.isAvailable()) {
            System.out.println(room.getRoomId() + " is not booked, so there is nothing to cancel.");
            return;
        }
        Booking promoted = service.cancelBooking(room);
        System.out.println("The booking for " + room.getRoomId() + " was cancelled.");
        if (promoted == null) {
            System.out.println("Nobody was waiting, so " + room.getRoomId() + " is now available.");
        } else {
            System.out.println("Next on the waiting list: " + promoted.getRequest());
            System.out.println("Confirmed: " + room.getRoomId() + " is booked (booking " + promoted.getBookingId() + ").");
        }
    }

    private void viewWaitingList() {
        System.out.println("\n--- Waiting List ---");
        Room room = readRoom();
        if (room == null) {
            return;
        }
        ArrayList<Request> list = service.waitingList(room);
        if (list.isEmpty()) {
            System.out.println("Nobody is waiting for " + room.getRoomId() + ".");
            return;
        }
        System.out.println("\nWaiting for " + room.getRoomId() + " (best priority first):");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + list.get(i));
        }
    }

    // ---------- Timetable actions ----------

    private void checkClashes() {
        System.out.println("\n--- Check Timetable Clashes ---");
        for (Course course : service.getCourses()) {
            System.out.printf("  %-7s %s%n", course.getCourseCode(), course.getTitle());
        }
        ArrayList<Course> chosen = readCourses();
        if (chosen.isEmpty()) {
            return;
        }

        Graph<Course> graph = service.buildClashGraph(chosen);
        System.out.println("\nClashing pairs:");
        int clashes = 0;
        for (int i = 0; i < chosen.size(); i++) {
            for (int j = i + 1; j < chosen.size(); j++) {
                Course a = chosen.get(i);
                Course b = chosen.get(j);
                if (graph.hasEdge(a, b)) {
                    clashes++;
                    System.out.println("  " + a.getCourseCode() + " and " + b.getCourseCode() + ": " + overlapText(a, b));
                }
            }
        }
        if (clashes == 0) {
            System.out.println("  None. This timetable has no clashes.");
            return;
        }

        System.out.println("\nCourses linked by clashes (DFS groups):");
        for (ArrayList<Course> group : service.clashGroups(graph)) {
            String codes = "";
            for (Course course : group) {
                codes += course.getCourseCode() + " ";
            }
            System.out.println("  " + codes.trim());
        }
    }

    /** Keeps asking until the user types at least two real course codes. A = all, empty = back. */
    private ArrayList<Course> readCourses() {
        while (true) {
            String text = input.readText("Course codes separated by spaces (A = all, Enter = back): ").toUpperCase();
            if (text.isEmpty()) {
                return new ArrayList<>();
            }
            if (text.equals("A")) {
                return new ArrayList<>(service.getCourses());
            }
            ArrayList<Course> chosen = new ArrayList<>();
            boolean allFound = true;
            for (String code : text.split(" ")) {
                if (code.isEmpty()) {
                    continue;
                }
                Course course = service.findCourse(code);
                if (course == null) {
                    System.out.println("Course \"" + code + "\" was not found.");
                    allFound = false;
                } else if (!chosen.contains(course)) {
                    chosen.add(course);
                }
            }
            if (allFound && chosen.size() >= 2) {
                return chosen;
            }
            if (allFound) {
                System.out.println("Please enter at least two different courses.");
            }
        }
    }

    /** The first pair of time slots where two courses overlap, e.g. "SUNDAY 10:00-11:30 / SUNDAY 11:00-12:30". */
    private String overlapText(Course a, Course b) {
        for (TimeSlot slotA : a.getSlots()) {
            for (TimeSlot slotB : b.getSlots()) {
                if (slotA.overlaps(slotB)) {
                    return slotA + " / " + slotB;
                }
            }
        }
        return "";
    }

    // ---------- Search and sort actions ----------

    private void showRooms(String title, ArrayList<Room> rooms) {
        System.out.println("\n--- " + title + " ---");
        System.out.printf("  %-9s %-11s %8s  %-10s %10s%n", "Room", "Type", "Capacity", "Status", "Popularity");
        for (Room room : rooms) {
            String status = room.isAvailable() ? "Available" : "Full";
            System.out.printf("  %-9s %-11s %8d  %-10s %10d%n",
                    room.getRoomId(), room.getType(), room.getCapacity(), status, room.getPopularity());
        }
        System.out.println("Total: " + rooms.size() + " rooms (sorted with merge sort)");
    }

    private void compareSearches() {
        System.out.println("\n--- Search by ID: Linear vs Binary ---");
        String roomId = input.readText("Room ID (e.g. B5-003, Enter = back): ").toUpperCase();
        if (roomId.isEmpty()) {
            return;
        }

        SearchResult linear = service.linearSearch(roomId);
        SearchResult binary = service.binarySearch(roomId);
        System.out.println("\nList size: " + service.roomCount() + " rooms");
        System.out.println("Linear search (unsorted list): " + searchText(linear));
        System.out.println("Binary search (sorted by ID):  " + searchText(binary));

        Room room = service.findRoom(roomId);
        if (room != null) {
            System.out.println("\nFound: " + room);
        }
    }

    /** e.g. "found at index 4 after 5 comparisons". */
    private String searchText(SearchResult result) {
        if (result.isFound()) {
            return "found at index " + result.getIndex() + " after " + result.getSteps() + " comparisons";
        }
        return "not found after " + result.getSteps() + " comparisons";
    }

    // ---------- Helpers ----------

    /** Prints a numbered submenu and returns the user's choice (0 means back). */
    private int showSubmenu(String title, String... options) {
        System.out.println("\n--- " + title + " ---");
        for (int i = 0; i < options.length; i++) {
            System.out.println(" " + (i + 1) + ". " + options[i]);
        }
        System.out.println(" 0. Back to main menu");
        System.out.println(LINE);
        return input.readChoice(options.length);
    }

    /** Keeps asking until the user types a real room ID. Enter = back (returns null). */
    private Room readRoom() {
        while (true) {
            String roomId = input.readText("Room ID (e.g. B5-003, Enter = back): ").toUpperCase();
            if (roomId.isEmpty()) {
                return null;
            }
            Room room = service.findRoom(roomId);
            if (room != null) {
                return room;
            }
            System.out.println("Room \"" + roomId + "\" was not found. Try again.");
        }
    }

    /** Keeps asking until the user types something. */
    private String readNonEmpty(String prompt) {
        while (true) {
            String text = input.readText(prompt);
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This cannot be empty.");
        }
    }

    /** Keeps asking until the user types a real building ID. L = list, Enter = back (returns null). */
    private Building readBuilding(String label) {
        while (true) {
            String id = input.readText(label + " (building ID, L = list, Enter = back): ").toUpperCase();
            if (id.isEmpty()) {
                return null;
            }
            if (id.equals("L")) {
                for (Building b : data.getBuildings()) {
                    System.out.printf("  %-5s %s%n", b.getId(), b.getName());
                }
                continue;
            }
            Building building = data.findBuilding(id);
            if (building != null) {
                return building;
            }
            System.out.println("Building \"" + id + "\" was not found. Try again, or type L to see the list.");
        }
    }
}
