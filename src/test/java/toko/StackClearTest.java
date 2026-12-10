package toko;

import toko.ds.MyStack;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

/** Tes regresi issue #53: MyStack.clear menyisakan satu elemen. */
public class StackClearTest {
    public static void testClearMengosongkanStack() {
        MyStack<Integer> s = new MyStack<>();
        for (int i = 0; i < 5; i++) s.push(i);
        s.clear();
        assertTrue(s.isEmpty(), "stack harus kosong setelah clear");
        assertEquals(0, s.size());
    }

    public static void testClearSatuElemen() {
        MyStack<String> s = new MyStack<>();
        s.push("a");
        s.clear();
        assertTrue(s.isEmpty(), "stack satu elemen harus kosong setelah clear");
        assertEquals(0, s.size());
    }
}
