package toko;

import toko.ds.MyHashMap;
import toko.testkit.T;

public class MyHashMapResizeTest {
    public static void testResizePreservesEveryCollidingEntry() {
        MyHashMap<Integer, String> map = new MyHashMap<>();
        int entries = 193;
        int stride = 256;

        for (int i = 0; i < entries; i++) {
            map.put(i * stride, "value-" + i);
        }

        T.assertEquals(entries, map.size());
        for (int i = 0; i < entries; i++) {
            T.assertEquals("value-" + i, map.get(i * stride));
        }
    }
}
