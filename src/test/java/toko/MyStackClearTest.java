package toko;

import toko.ds.MyStack;

import java.util.NoSuchElementException;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertThrows;
import static toko.testkit.T.assertTrue;

public class MyStackClearTest {
    public static void testClearBanyakElemen() {
        MyStack<Integer> s = new MyStack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.clear();
        assertEquals(0, s.size());
        assertTrue(s.isEmpty(), "stack seharusnya kosong setelah clear");
        assertThrows(NoSuchElementException.class, s::pop);
    }

    public static void testClearSatuElemen() {
        MyStack<String> s = new MyStack<>();
        s.push("satu");
        s.clear();
        assertEquals(0, s.size());
        assertTrue(s.isEmpty(), "stack satu elemen seharusnya kosong setelah clear");
    }
}
