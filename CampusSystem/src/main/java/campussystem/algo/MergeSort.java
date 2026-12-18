package campussystem.algo;

import java.util.ArrayList;
import java.util.Comparator;

/** Merge sort. The comparator decides the order (capacity, availability or popularity). */
public class MergeSort {

    /** O(n log n) time, O(n) space. Stable. */
    public static <T> void sort(ArrayList<T> list, Comparator<T> order) {
        mergeSort(list, 0, list.size() - 1, order);
    }

    /** Split, sort each half, then merge. */
    private static <T> void mergeSort(ArrayList<T> list, int left, int right, Comparator<T> order) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(list, left, mid, order);
        mergeSort(list, mid + 1, right, order);
        merge(list, left, mid, right, order);
    }

    /** Join left..mid and mid+1..right using a temp list. */
    private static <T> void merge(ArrayList<T> list, int left, int mid, int right, Comparator<T> order) {
        ArrayList<T> temp = new ArrayList<>();
        int i = left;
        int j = mid + 1;
        while (i <= mid && j <= right) {
            if (order.compare(list.get(i), list.get(j)) <= 0) { // <= keeps equal items in order
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }
        while (i <= mid) {
            temp.add(list.get(i++));
        }
        while (j <= right) {
            temp.add(list.get(j++));
        }
        for (int t = 0; t < temp.size(); t++) {
            list.set(left + t, temp.get(t));
        }
    }
}
