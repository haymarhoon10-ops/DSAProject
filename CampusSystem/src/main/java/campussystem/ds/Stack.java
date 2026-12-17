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
        Node<T> node = new Node<>(value);
        node.next = top;
        top = node;
        size++;
    }

    /** Null if empty. O(1) */
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    /** Null if empty. O(1) */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return top.value;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
