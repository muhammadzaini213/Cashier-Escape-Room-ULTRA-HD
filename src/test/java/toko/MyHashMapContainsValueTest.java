package toko;

import toko.ds.MyHashMap;

import static toko.testkit.T.assertTrue;

/** Tes regresi issue #30: containsValue harus memeriksa seluruh rantai bucket. */
public class MyHashMapContainsValueTest {
    public static void testContainsValueMenemukanNilaiDiEkorRantai() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        // Kapasitas awal 4: kunci 0 dan 4 bertabrakan di bucket 0.
        // Node baru disisipkan di kepala, jadi nilai "ekor" berada di ujung rantai.
        m.put(0, "ekor");
        m.put(4, "kepala");
        assertTrue(m.containsValue("kepala"), "nilai di kepala rantai harus ditemukan");
        assertTrue(m.containsValue("ekor"), "nilai di ekor rantai harus ditemukan");
    }

    public static void testContainsValueRantaiTigaNode() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        m.put(1, "c");
        m.put(5, "b");
        m.put(9, "a");
        assertTrue(m.containsValue("c"), "nilai di ekor rantai 3 node harus ditemukan");
        assertTrue(m.containsValue("b"), "nilai di tengah rantai harus ditemukan");
    }

    public static void testContainsValueNilaiTidakAda() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        m.put(0, "x");
        m.put(4, "y");
        assertTrue(!m.containsValue("z"), "z seharusnya tidak ada");
    }
}
