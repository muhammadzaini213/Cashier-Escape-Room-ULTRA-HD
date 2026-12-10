package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;

/** Tes regresi issue #95: countRange harus inklusif di kedua batas. */
public class AvlMapCountRangeTest {
    public static void testCountRangeInklusifKeduaBatas() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(3, "a");
        m.put(5, "b");
        m.put(7, "c");
        assertEquals(3, m.countRange(3, 7));
    }
}
