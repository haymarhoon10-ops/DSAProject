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
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
        size++;
    }

    /** Remove from the front, null if empty. O(1) */
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T value = front.value;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return value;
    }

    /** Null if empty. O(1) */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return front.value;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}
