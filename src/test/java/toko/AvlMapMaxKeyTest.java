package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;

public class AvlMapMaxKeyTest {
    public static void testMaxKeyHanyaAnakKanan() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(1, "a");
        m.put(2, "b");
        assertEquals(2, m.maxKey());
    }

    public static void testMaxKeyHanyaAnakKiri() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(2, "b");
        m.put(1, "a");
        assertEquals(2, m.maxKey());
    }
}