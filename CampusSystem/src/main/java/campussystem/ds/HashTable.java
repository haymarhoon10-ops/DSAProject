package campussystem.ds;

/** Hash table with chaining. For rooms by ID. */
public class HashTable<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;
        Entry<K, V> next;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final int START_CAPACITY = 16;
    private static final double MAX_LOAD = 0.75;

    private Entry<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTable() {
        buckets = (Entry<K, V>[]) new Entry[START_CAPACITY];
    }

    /** Add or replace. O(1) average */
    public void put(K key, V value) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Null if missing. O(1) average */
    public V get(K key) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Returns the old value, null if missing. O(1) average */
    public V remove(K key) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean containsKey(K key) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Key to bucket index (hashCode can be negative). */
    private int indexFor(K key) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Double the buckets and re-add entries. O(n) */
    private void resize() {
        throw new UnsupportedOperationException("TODO");
    }
}
