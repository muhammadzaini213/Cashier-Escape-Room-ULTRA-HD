package toko;

import java.util.Arrays;
import toko.ds.MyQueue;

import static toko.testkit.T.assertEquals;

public class MyQueueToArrayTest {
    public static void testToArrayMemuatSemuaElemen() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        assertEquals("[A, B, C]", Arrays.toString(q.toArray()));
    }
}