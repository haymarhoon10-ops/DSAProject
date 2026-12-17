package campussystem.ds;

import java.util.ArrayList;

/** Smallest item comes out first. For waiting lists and Dijkstra. */
public class MinHeap<T extends Comparable<T>> {

    private final ArrayList<T> items = new ArrayList<>();

    /** O(log n) */
    public void insert(T value) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Null if empty. O(log n) */
    public T extractMin() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Null if empty. O(1) */
    public T peek() {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Smallest to largest, heap unchanged. O(n log n) */
    public ArrayList<T> toSortedList() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Move up while smaller than the parent. */
    private void siftUp(int index) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Move down while bigger than a child. */
    private void siftDown(int index) {
        throw new UnsupportedOperationException("TODO");
    }

    private void swap(int a, int b) {
        throw new UnsupportedOperationException("TODO");
    }
}
