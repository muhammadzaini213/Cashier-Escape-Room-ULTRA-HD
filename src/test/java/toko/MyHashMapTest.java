package toko;

import toko.ds.MyHashMap;
import toko.ds.MyMap;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class MyHashMapTest {
    public static void testPutGet() {
        MyMap<String, Integer> m = new MyHashMap<>();
        m.put("a", 1);
        m.put("b", 2);
        assertEquals(1, m.get("a"));
        assertEquals(2, m.get("b"));
        assertEquals(2, m.size());
    }

    public static void testOverwriteMengembalikanNilaiLama() {
        MyMap<String, Integer> m = new MyHashMap<>();
        m.put("a", 1);
        assertEquals(1, m.put("a", 5));
        assertEquals(5, m.get("a"));
        assertEquals(1, m.size());
    }

    public static void testKunciTidakAda() {
        MyMap<String, Integer> m = new MyHashMap<>();
        assertEquals(null, m.get("x"));
        assertTrue(!m.containsKey("x"), "x seharusnya tidak ada");
    }

    public static void testResizeMempertahankanSemuaEntriCollision() {
        MyMap<Integer, String> m = new MyHashMap<>();
        m.put(0, "nol");
        m.put(4, "empat");
        m.put(8, "delapan");
        m.put(12, "dua belas");
        assertEquals(4, m.size());
        assertEquals("nol", m.get(0));
        assertEquals("empat", m.get(4));
        assertEquals("delapan", m.get(8));
        assertEquals("dua belas", m.get(12));
    }
}
