package toko;

import toko.ds.MyHashMap;

import static toko.testkit.T.assertTrue;

public class HashMapContainsValueTest {
    public static void testMenemukanNilaiDiUjungRantaiBucket() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        m.put(0, "awal");
        m.put(4, "tengah");
        m.put(8, "kepala");
        assertTrue(m.containsValue("awal"), "nilai di ujung rantai bucket seharusnya ditemukan");
        assertTrue(m.containsValue("tengah"), "nilai di tengah rantai bucket seharusnya ditemukan");
        assertTrue(m.containsValue("kepala"), "nilai di kepala rantai bucket seharusnya ditemukan");
        assertTrue(!m.containsValue("tidakAda"), "nilai yang tidak ada seharusnya false");
    }

    public static void testMapDenganSatuElemenDanBucketKosong() {
        MyHashMap<Integer, String> m = new MyHashMap<>();
        m.put(0, "tunggal");
        assertTrue(m.containsValue("tunggal"), "nilai tunggal di bucket seharusnya ditemukan");
        assertTrue(!m.containsValue("lain"), "nilai yang tidak ada pada map satu elemen seharusnya false");
    }
}
