package toko.ds;

import java.util.Objects;

public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 8;
    private static final double LOAD_FACTOR = 0.75;

    private static final class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.buckets = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        this.size = 0;
    }

    @SuppressWarnings("unchecked")
    public MyHashMap(int initialCapacity) {
        int cap = Math.max(1, initialCapacity);
        this.buckets = (Node<K, V>[]) new Node[cap];
        this.size = 0;
    }

    private int indexFor(Object key, int length) {
        if (key == null) {
            return 0;
        }
        int h = key.hashCode();
        h ^= (h >>> 16);
        return Math.floorMod(h, length);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public V get(Object key) {
        int idx = indexFor(key, buckets.length);
        Node<K, V> current = buckets[idx];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(Object key) {
        return get(key) != null || hasNullKeyEntry(key);
    }

    private boolean hasNullKeyEntry(Object key) {
        if (key != null) {
            return false;
        }
        Node<K, V> current = buckets[0];
        while (current != null) {
            if (current.key == null) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public V put(K key, V value) {
        if ((double) (size + 1) > buckets.length * LOAD_FACTOR) {
            resize();
        }

        int idx = indexFor(key, buckets.length);
        Node<K, V> current = buckets[idx];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }

        buckets[idx] = new Node<>(key, value, buckets[idx]);
        size++;
        return null;
    }

    public V remove(Object key) {
        int idx = indexFor(key, buckets.length);
        Node<K, V> current = buckets[idx];
        Node<K, V> prev = null;

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (prev == null) {
                    buckets[idx] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = buckets.length * 2;
        Node<K, V>[] newBuckets = (Node<K, V>[]) new Node[newCapacity];

        for (int i = 0; i < buckets.length; i++) {
            Node<K, V> current = buckets[i];
            while (current != null) {
                // Simpan referensi node berikutnya sebelum pointer current dipindahkan
                Node<K, V> next = current.next;
                int newIdx = indexFor(current.key, newCapacity);
                current.next = newBuckets[newIdx];
                newBuckets[newIdx] = current;
                current = next;
            }
        }

        buckets = newBuckets;
    }
}
