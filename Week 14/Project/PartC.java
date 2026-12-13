import java.util.LinkedList;

class MyHashMap<K, V> {

    static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public String toString() {
            return key + "=" + value;
        }
    }

    private static final double MaxLoadFactor = 0.75;

    private int capacity = 16;
    private int size = 0;
    private LinkedList<Entry<K, V>>[] buckets = createBuckets();

    @SuppressWarnings("unchecked")
    private LinkedList<Entry<K, V>>[] createBuckets() {
        LinkedList<Entry<K, V>>[] newBuckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            newBuckets[i] = new LinkedList<>();
        }
        return newBuckets;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    private Entry<K, V> findEntry(K key) {
        for (Entry<K, V> entry : buckets[hash(key)]) {
            if (entry.key.equals(key)) {
                return entry;
            }
        }
        return null;
    }

    public void put(K key, V value) {
        Entry<K, V> entry = findEntry(key);
        if (entry != null) {
            entry.value = value;
        } else {
            buckets[hash(key)].add(new Entry<>(key, value));
            size++;
            if (size > capacity * MaxLoadFactor) {
                rehash();
            }
        }
    }

    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.value;
    }

    public void remove(K key) {
        Entry<K, V> entry = findEntry(key);
        if (entry != null) {
            buckets[hash(key)].remove(entry);
            size--;
        }
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    public int size() {
        return size;
    }

    private void rehash() {
        LinkedList<Entry<K, V>>[] oldBuckets = buckets;
        capacity = capacity * 2;
        buckets = createBuckets();
        size = 0;

        for (LinkedList<Entry<K, V>> bucket : oldBuckets) {
            for (Entry<K, V> entry : bucket) {
                put(entry.key, entry.value);
            }
        }
    }

    public void printBuckets() {
        for (int i = 0; i < capacity; i++) {
            System.out.println("Bucket " + i + ": " + buckets[i]);
        }
    }
}

public class PartC {
    public static void main(String[] args) {
        String[] names = { "Emma", "Liam", "Olivia", "Noah", "Ava", "Ethan", "Sophia", "Mason", "Isabella", "Lucas",
                "Mia", "Harper", "James", "Charlotte", "Amelia", "Benjamin", "Henry", "Ella", "Jack", "Grace" };

        MyHashMap<String, Integer> map = new MyHashMap<>();
        for (int i = 0; i < names.length; i++) {
            map.put(names[i], i + 1);
        }

        map.printBuckets();

        System.out.println("Size: " + map.size());
        System.out.println("Get Emma: " + map.get("Emma"));

        map.remove("Liam");
        System.out.println("Contains Liam after removing: " + map.containsKey("Liam"));
        System.out.println("Size: " + map.size());
    }
}
