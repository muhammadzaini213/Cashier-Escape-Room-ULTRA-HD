package toko;

import toko.ds.MyQueue;

import java.util.Arrays;

import static toko.testkit.T.assertEquals;

public class MyQueueToArrayTest {
    public static void testToArrayMemuatSemuaElemen() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("a");
        q.enqueue("b");
        q.enqueue("c");
        assertEquals("[a, b, c]", Arrays.toString(q.toArray()));
    }

    public static void testToArraySatuElemen() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("x");
        assertEquals("[x]", Arrays.toString(q.toArray()));
    }

    public static void testToArrayKosong() {
        MyQueue<String> q = new MyQueue<>();
        assertEquals("[]", Arrays.toString(q.toArray()));
    }

    public static void testToArraySetelahDequeue() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("a");
        q.enqueue("b");
        q.enqueue("c");
        q.dequeue();
        assertEquals("[b, c]", Arrays.toString(q.toArray()));
    }
}
