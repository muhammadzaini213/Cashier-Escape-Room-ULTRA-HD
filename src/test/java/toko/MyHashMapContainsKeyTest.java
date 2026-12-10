package toko;

import toko.ds.MyHashMap;
import toko.testkit.T;

public class MyHashMapContainsKeyTest {
    public static void testContainsKeyChecksEqualKeys() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put(new String("kopi"), null);
        T.assertTrue(map.containsKey(new String("kopi")), "kunci yang setara harus ditemukan");
    }

    public static void testContainsKeyRejectsDistinctKeysWithSameHashAndLength() {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("Aa", 1);
        T.assertEquals("Aa".hashCode(), "BB".hashCode());
        T.assertEquals(false, map.containsKey("BB"));
    }
}
