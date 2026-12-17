package campussystem.ds;

/** Hash table with separate chaining. For rooms by ID. */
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

    private static final int START_CAPACITY = 11; // prime
    private static final double MAX_LOAD = 0.75;

    private Entry<K, V>[] table;
    private int size;

    public HashTable() {
        table = newTable(START_CAPACITY);
    }

    /** Add or replace. O(1) average */
    public void put(K key, V value) {
        Entry<K, V> entry = find(key);
        if (entry != null) {
            entry.value = value;
            return;
        }
        addToChain(new Entry<>(key, value));
        size++;
        if ((double) size / table.length > MAX_LOAD) {
            rehash();
        }
    }

    /** Null if missing. O(1) average */
    public V get(K key) {
        Entry<K, V> entry = find(key);
        return entry == null ? null : entry.value;
    }

    /** Returns the old value, null if missing. O(1) average */
    public V remove(K key) {
        int index = hash(key);
        Entry<K, V> previous = null;
        Entry<K, V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(K key) {
        return find(key) != null;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /** h(k) = hashCode mod m, never negative. */
    private int hash(K key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    /** Walk one chain, null if missing. */
    private Entry<K, V> find(K key) {
        Entry<K, V> current = table[hash(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    /** Add at the end of the chain. */
    private void addToChain(Entry<K, V> entry) {
        int index = hash(entry.key);
        if (table[index] == null) {
            table[index] = entry;
            return;
        }
        Entry<K, V> current = table[index];
        while (current.next != null) {
            current = current.next;
        }
        current.next = entry;
    }

    /** Grow to the next prime >= 2m and re-add every entry. O(n) */
    private void rehash() {
        Entry<K, V>[] oldTable = table;
        table = newTable(nextPrime(2 * oldTable.length));
        for (Entry<K, V> chain : oldTable) {
            Entry<K, V> current = chain;
            while (current != null) {
                Entry<K, V> next = current.next;
                current.next = null;
                addToChain(current);
                current = next;
            }
        }
    }

    private static int nextPrime(int number) {
        while (!isPrime(number)) {
            number++;
        }
        return number;
    }

    private static boolean isPrime(int number) {
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return number > 1;
    }

    /** Java cannot create a generic array directly. */
    @SuppressWarnings("unchecked")
    private static <K, V> Entry<K, V>[] newTable(int capacity) {
        return (Entry<K, V>[]) new Entry[capacity];
    }
}
