package campussystem.ds;

import java.util.ArrayList;

/** Smallest item comes out first. For waiting lists and Dijkstra. */
public class MinHeap<T extends Comparable<T>> {

    private final ArrayList<T> heap = new ArrayList<>();

    /** Append, then sift up. O(log n) */
    public void insert(T value) {
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    /** Move last to root, then sift down. Null if empty. O(log n) */
    public T removeMin() {
        if (heap.isEmpty()) {
            return null;
        }
        T min = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return min;
    }

    /** Null if empty. O(1) */
    public T peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    /** Smallest to largest, heap unchanged. O(n log n) */
    public ArrayList<T> toSortedList() {
        MinHeap<T> copy = new MinHeap<>();
        copy.heap.addAll(heap);
        ArrayList<T> sorted = new ArrayList<>();
        while (!copy.isEmpty()) {
            sorted.add(copy.removeMin());
        }
        return sorted;
    }

    /** Move up while smaller than the parent. */
    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(parent).compareTo(heap.get(i)) <= 0) {
                return;
            }
            swap(parent, i);
            i = parent;
        }
    }

    /** Swap with the smaller child while bigger than it. */
    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
            if (left < heap.size() && heap.get(left).compareTo(heap.get(smallest)) < 0) {
                smallest = left;
            }
            if (right < heap.size() && heap.get(right).compareTo(heap.get(smallest)) < 0) {
                smallest = right;
            }
            if (smallest == i) {
                return;
            }
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int a, int b) {
        T temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }
}
