package toko;

import toko.ds.MyHashMap;

import static toko.testkit.T.assertEquals;

public class MyHashMapNegativeHashTest {
    public static void testKunciHashNegatif() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        m.put(-1, "a");
        assertEquals("a", m.get(-1));
    }

    public static void testHashMinimumSetelahResize() {
        MyHashMap<Integer, Integer> m = new MyHashMap<>();
        m.put(Integer.MIN_VALUE, 0);
        for (int k = -1; k >= -10; k--) m.put(k, k);
        assertEquals(0, m.get(Integer.MIN_VALUE));
        assertEquals(-10, m.get(-10));
    }
}