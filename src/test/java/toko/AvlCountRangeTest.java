package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;

public class AvlCountRangeTest {
    public static void testBatasBawahDanAtasInklusif() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(1, "v1");
        m.put(3, "v3");
        m.put(5, "v5");
        m.put(7, "v7");
        m.put(9, "v9");
        assertEquals(3, m.countRange(3, 7));
    }

    public static void testRentangSatuTitik() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(3, "v3");
        m.put(5, "v5");
        m.put(7, "v7");
        assertEquals(1, m.countRange(5, 5));
    }
}
