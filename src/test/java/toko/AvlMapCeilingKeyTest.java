package toko;

import toko.ds.AvlMap;
import toko.testkit.T;

public class AvlMapCeilingKeyTest {
    public static void testCeilingKeyBetweenExistingKeys() {
        AvlMap<Integer, String> map = new AvlMap<>();
        for (int key : new int[] {20, 10, 30, 27}) map.put(key, "item");

        T.assertEquals(27, map.ceilingKey(25));
        T.assertEquals(20, map.ceilingKey(11));
    }

    public static void testCeilingKeyAtAndBeyondBounds() {
        AvlMap<Integer, String> map = new AvlMap<>();
        T.assertEquals(null, map.ceilingKey(20));
        for (int key : new int[] {20, 10, 30}) map.put(key, "item");

        T.assertEquals(10, map.ceilingKey(5));
        T.assertEquals(20, map.ceilingKey(20));
        T.assertEquals(null, map.ceilingKey(35));
    }
}
