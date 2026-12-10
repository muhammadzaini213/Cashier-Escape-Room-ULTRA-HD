package toko;

import toko.ds.MyStack;

import java.util.NoSuchElementException;

import static toko.testkit.T.assertThrows;

public class MyStackPeekKosongTest {
    public static void testPeekKosongMelemparNoSuchElement() {
        assertThrows(NoSuchElementException.class, () -> new MyStack<Integer>().peek());
    }
}