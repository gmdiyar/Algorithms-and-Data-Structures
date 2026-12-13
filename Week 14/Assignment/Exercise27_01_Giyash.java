import java.util.ArrayList;
import java.util.Scanner;

class MyHashMap<K, V> {

    private static final int CAPACITY = 16;

    private static class Entry<K, V> {
        private final K key;
        private V value;
        private Entry<K, V> next;

        public Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private final Entry<K, V>[] buckets;
    private int size = 0;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = (Entry<K, V>[]) new Entry[CAPACITY];
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode()) % buckets.length;
    }

    private Entry<K, V> findEntry(K key) {
        Entry<K, V> current = buckets[getIndex(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public V put(K key, V value) {
        Entry<K, V> existing = findEntry(key);
        if (existing != null) {
            V oldValue = existing.value;
            existing.value = value;
            return oldValue;
        }

        int index = getIndex(key);
        buckets[index] = new Entry<>(key, value, buckets[index]);
        size++;
        return null;
    }

    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        return entry == null ? null : entry.value;
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    public V remove(K key) {
        int index = getIndex(key);
        Entry<K, V> previous = null;
        Entry<K, V> current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = current.next;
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

    public int size() {
        return size;
    }
}

public class Exercise27_01_Giyash {

    private static ArrayList<Integer> readIntegers(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            ArrayList<Integer> numbers = new ArrayList<>();
            try {
                for (String token : line.split("\\s+")) {
                    numbers.add(Integer.parseInt(token));
                }
                return numbers;
            } catch (NumberFormatException e) {
                System.out.println("Please enter whole numbers separated by spaces.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MyHashMap<Integer, String> map = new MyHashMap<>();

        for (int key : readIntegers(input, "Enter integer keys separated by spaces: ")) {
            map.put(key, "Value " + key);
        }

        for (int key : readIntegers(input, "Enter keys to check: ")) {
            System.out.println("containsKey(" + key + "): " + map.containsKey(key)
                    + ", get(" + key + "): " + map.get(key));
        }

        int keyToRemove = readIntegers(input, "Enter a key to remove: ").get(0);

        System.out.println("Size before removal: " + map.size());
        System.out.println("remove(" + keyToRemove + "): " + map.remove(keyToRemove));
        System.out.println("Size after removal: " + map.size());
        System.out.println("containsKey(" + keyToRemove + "): " + map.containsKey(keyToRemove));

        input.close();
    }

    // Sample input:

    // Enter integer keys separated by spaces: 1 17 33 5 42
    // Enter keys to check: 17 99
    // containsKey(17): true, get(17): Value 17
    // containsKey(99): false, get(99): null
    // Enter a key to remove: 17
    // Size before removal: 5
    // remove(17): Value 17
    // Size after removal: 4
    // containsKey(17): false
}
