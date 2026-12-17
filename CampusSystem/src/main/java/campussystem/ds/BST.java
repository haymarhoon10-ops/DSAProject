package campussystem.ds;

import java.util.ArrayList;

/** Binary search tree. For room categories. */
public class BST<K extends Comparable<K>, V> {

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V> root;
    private int size;

    /** Add or replace. O(log n) average */
    public void insert(K key, V value) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Null if missing. O(log n) average */
    public V search(K key) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Values in key order. O(n) */
    public ArrayList<V> inOrder() {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Recursive helper. */
    private void inOrder(Node<K, V> node, ArrayList<V> result) {
        throw new UnsupportedOperationException("TODO");
    }
}
