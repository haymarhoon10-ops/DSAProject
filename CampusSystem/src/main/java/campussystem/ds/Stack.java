package campussystem.ds;

/** Last in, first out. For navigation history. */
public class Stack<T> {

    private static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> top;
    private int size;

    /** O(1) */
    public void push(T value) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Null if empty. O(1) */
    public T pop() {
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
