/**
*  HashTable.java - Starter code for the HashTable class
*  It contains the buckets in the table array. The array is initialized to size 11. 
*  Students are expected to fill in the methods and follow the steps in each method. 
*
* @author [Alark Joshi]
* @github [alark]
* @version [11/12/2025]
 */



public class HashTable<K, V> {
    private static final int INITIAL_CAPACITY = 11;
    private Entry<K, V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new Entry[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Hash function: returns an index in the range [0, capacity)
     */
    private int hash(K key) {
        return Math.abs(key.hashCode() % table.length);
    }

    /**
     * Put a key-value pair into the hashtable.
     * If the key already exists, update its value.
     * Uses linear probing to handle collisions.
     */
    public void put(K key, V value) {
        // TODO: Implement linear probing put
        // Steps:
        // 1. Calculate hash index
        // 2. If slot is empty, insert entry
        // 3. If slot contains same key, update value
        // 4. If slot contains different key, probe forward (linear probing)
        // 5. Increment size only if adding new key
    }

    /**
     * Get the value associated with a key.
     * Returns null if key not found.
     */
    public V get(K key) {
        // TODO: Implement linear probing get
        // Steps:
        // 1. Calculate hash index
        // 2. If slot is empty, return null
        // 3. If slot contains the key, return value
        // 4. If slot contains different key, probe forward until found or empty slot
        return null; 
    }

    /**
     * Check if a key exists in the hashtable.
     */
    public boolean containsKey(K key) {
        // TODO: Implement using get()
        return false; 
    }

    /**
     * Remove a key-value pair from the hashtable.
     * Return the value if found, null otherwise.
     */
    public V remove(K key) {
        // TODO: Implement removal (more complex with linear probing)
        // Hint: You may need to mark deleted entries differently than empty slots
        return null; 
    }

    /**
     * Return the number of key-value pairs in the hashtable.
     */
    public int size() {
        return size;
    }

    /**
     * DEBUG: Print the contents of the hashtable to see where elements are stored.
     * Useful for verifying collisions.
     */
    public void printTable() {
        System.out.println("\n=== Hash Table Contents ===");
        for (int i = 0; i < table.length; i++) {
            if (table[i] == null) {
                System.out.println("[" + i + "]: empty");
            } else {
                System.out.println("[" + i + "]: " + table[i].key + " -> " + table[i].value);
            }
        }
        System.out.println("===========================\n");
    }

    /**
     * Inner class to represent a key-value entry in the table.
     */
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
