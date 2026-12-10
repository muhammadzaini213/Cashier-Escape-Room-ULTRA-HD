package toko;

import java.util.NoSuchElementException;
import toko.ds.MyStack;
import toko.testkit.T;

public class StackEmptyPeekTest {
    public static void testPeekOnEmptyStackThrowsNoSuchElementException() {
        MyStack<Integer> stack = new MyStack<>();
        T.assertThrows(NoSuchElementException.class, stack::peek);
    }

    public static void testPeekPreservesTopAndThrowsAfterLastPop() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(42);
        T.assertEquals(42, stack.peek());
        T.assertEquals(42, stack.pop());
        T.assertThrows(NoSuchElementException.class, stack::peek);
    }
}
