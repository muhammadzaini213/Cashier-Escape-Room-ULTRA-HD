package toko;

import toko.ds.MyHashMap;
import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class MyHashMapResizeTest {

    private static final class FixedBucketKey {
        private final int id;
        private final int bucketHash;

        FixedBucketKey(int id, int bucketHash) {
            this.id = id;
            this.bucketHash = bucketHash;
        }

        @Override
        public int hashCode() {
            return bucketHash;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof FixedBucketKey)) return false;
            FixedBucketKey other = (FixedBucketKey) o;
            return id == other.id && bucketHash == other.bucketHash;
        }
    }

    public static void testResizeMempertahankanRantaiBucket() {
        MyHashMap<FixedBucketKey, String> map = new MyHashMap<>(4);

        FixedBucketKey k1 = new FixedBucketKey(1, 10);
        FixedBucketKey k2 = new FixedBucketKey(2, 10);
        FixedBucketKey k3 = new FixedBucketKey(3, 10);
        FixedBucketKey k4 = new FixedBucketKey(4, 10);
        FixedBucketKey k5 = new FixedBucketKey(5, 10);
        FixedBucketKey k6 = new FixedBucketKey(6, 10);

        map.put(k1, "satu");
        map.put(k2, "dua");
        map.put(k3, "tiga");
        map.put(k4, "empat");
        map.put(k5, "lima");
        map.put(k6, "enam");

        assertEquals(6, map.size());
        assertEquals("satu", map.get(k1));
        assertEquals("dua", map.get(k2));
        assertEquals("tiga", map.get(k3));
        assertEquals("empat", map.get(k4));
        assertEquals("lima", map.get(k5));
        assertEquals("enam", map.get(k6));
    }

    public static void testResizeBerulangDanHapusElemenDalamRantai() {
        MyHashMap<FixedBucketKey, Integer> map = new MyHashMap<>(2);

        FixedBucketKey[] keys = new FixedBucketKey[12];
        for (int i = 0; i < keys.length; i++) {
            keys[i] = new FixedBucketKey(i, 42);
            map.put(keys[i], i * 10);
        }

        assertEquals(12, map.size());
        assertEquals(80, map.remove(keys[8]));
        assertEquals(11, map.size());
        assertTrue(map.get(keys[8]) == null);
        assertEquals(110, map.get(keys[11]));
    }
}
