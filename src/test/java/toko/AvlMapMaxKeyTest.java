package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;

public class AvlMapMaxKeyTest {
    public static void testMaxKeyMengembalikanKunciTerbesar() {
        AvlMap<Integer, String> m = new AvlMap<>();
        for (int k = 1; k <= 7; k++) m.put(k, "v" + k);
        assertEquals(7, m.maxKey());
    }

    public static void testMaxKeyAkarTanpaAnakKiri() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(1, "a");
        m.put(2, "b");
        assertEquals(2, m.maxKey());
    }

    public static void testMaxKeyMapKosong() {
        AvlMap<Integer, String> m = new AvlMap<>();
        assertEquals(null, m.maxKey());
    }
}