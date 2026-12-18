package campussystem.algo;

import campussystem.model.Room;
import java.util.ArrayList;

/** Search for a room by ID, counting comparisons. */
public class Search {

    /** Check each room left to right. Works on any list. O(n) */
    public static SearchResult linear(ArrayList<Room> rooms, String roomId) {
        int comparisons = 0;
        for (int i = 0; i < rooms.size(); i++) {
            comparisons++;
            if (rooms.get(i).getRoomId().equals(roomId)) {
                return new SearchResult(i, comparisons);
            }
        }
        return new SearchResult(-1, comparisons);
    }

    /** Check the middle and halve the range. List must be sorted by ID. O(log n) */
    public static SearchResult binary(ArrayList<Room> rooms, String roomId) {
        int left = 0;
        int right = rooms.size() - 1;
        int comparisons = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            int result = rooms.get(mid).getRoomId().compareTo(roomId);
            if (result == 0) {
                return new SearchResult(mid, comparisons);
            } else if (result < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }
}
