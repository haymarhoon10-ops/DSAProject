package campussystem.ui;

import campussystem.algo.PathResult;
import campussystem.model.Building;
import campussystem.model.Room;
import campussystem.model.RoomType;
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
                case 1: notBuiltYet("Submit a request", "Queue"); break; // TODO
                case 2: notBuiltYet("Process next request", "Queue and MinHeap"); break; // TODO
                case 3: notBuiltYet("Cancel a booking", "MinHeap"); break; // TODO
                case 4: notBuiltYet("View a room's waiting list", "MinHeap"); break; // TODO
                default: return;
            }
            input.pause();
        }
    }

    private void timetableMenu() {
        while (true) {
            int choice = showSubmenu("Timetable Checker", "Enter courses and check clashes");
            switch (choice) {
                case 1: notBuiltYet("Check clashes", "Graph and DFS"); break; // TODO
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
                case 1: notBuiltYet("Sort by capacity", "Merge sort"); break; // TODO
                case 2: notBuiltYet("Sort by availability", "Merge sort"); break; // TODO
                case 3: notBuiltYet("Sort by popularity", "Merge sort"); break; // TODO
                case 4: notBuiltYet("Linear vs binary search", "Linear and binary search"); break; // TODO
                default: return;
            }
            input.pause();
        }
    }

    // ---------- Navigation actions ----------

    private void shortestRoute() {
        System.out.println("\n--- Shortest Route ---");
        Building from = readBuilding("From");
        Building to = readBuilding("To  ");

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
        Building to = readBuilding("To  ");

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
        String roomId = input.readText("Room ID (e.g. B5-003): ").toUpperCase();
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

    /** Keeps asking until the user types a real building ID. Typing L shows the list. */
    private Building readBuilding(String label) {
        while (true) {
            String id = input.readText(label + " (building ID, L = list): ").toUpperCase();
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

    /** Placeholder for an option whose structure or algorithm is not written yet. */
    private void notBuiltYet(String feature, String needs) {
        System.out.println("[" + feature + " is not built yet. Needs: " + needs + "]");
    }
}
