package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;

import static toko.testkit.T.assertEquals;

public class BubbleSortLastPassTest {
    private static String urut(Integer... isi) {
        Integer[] a = isi.clone();
        Sorter.bubbleSort(a, Comparator.naturalOrder());
        return Arrays.toString(a);
    }

    public static void testArrayTerbalikKecilTerurutPenuh() {
        assertEquals("[1, 2, 3]", urut(3, 2, 1));
    }

    public static void testDuaElemenTerbalik() {
        assertEquals("[1, 2]", urut(2, 1));
    }

    public static void testTerbalikLebihPanjang() {
        assertEquals("[1, 2, 3, 4, 5]", urut(5, 4, 3, 2, 1));
    }

    public static void testKasusTepiTidakCrash() {
        assertEquals("[]", urut());
        assertEquals("[7]", urut(7));
        assertEquals("[1, 2, 3]", urut(1, 2, 3));
    }
}
