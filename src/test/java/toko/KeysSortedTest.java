package toko;

import toko.ds.MyHashMap;

import java.util.Comparator;

import static toko.testkit.T.assertEquals;

public class KeysSortedTest {
    private static MyHashMap<String, Integer> map() {
        MyHashMap<String, Integer> m = new MyHashMap<>();
        m.put("b", 2);
        m.put("a", 1);
        m.put("c", 3);
        return m;
    }

    public static void testKeysSortedMenaik() {
        assertEquals("[a, b, c]", map().keysSorted(Comparator.naturalOrder()).toString());
    }

    public static void testKeysSortedMengikutiComparatorTerbalik() {
        assertEquals("[c, b, a]", map().keysSorted(Comparator.reverseOrder()).toString());
    }

    public static void testKeysSortedKosong() {
        MyHashMap<String, Integer> kosong = new MyHashMap<>();
        assertEquals("[]", kosong.keysSorted(Comparator.naturalOrder()).toString());
    }
}
