package campussystem.ds;

/** First in, first out. For student requests. */
public class Queue<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> front; // the next one to leave
    private Node<T> rear;  // the last one to arrive
    private int size;

    /** Add at the rear. O(1) */
    public void enqueue(T value) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Remove from the front, null if empty. O(1) */
    public T dequeue() {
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
}
