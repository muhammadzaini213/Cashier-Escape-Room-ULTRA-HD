package toko;

import java.util.Arrays;
import toko.sort.Sorter;

import static toko.testkit.T.assertEquals;

public class SorterReverseTest {
    public static void testReversePanjangGenap() {
        Integer[] a = {1, 2, 3, 4};
        Sorter.reverse(a);
        assertEquals("[4, 3, 2, 1]", Arrays.toString(a));
    }

    public static void testReversePanjangGanjil() {
        Integer[] a = {1, 2, 3};
        Sorter.reverse(a);
        assertEquals("[3, 2, 1]", Arrays.toString(a));
    }
}