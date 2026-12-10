package toko;

import toko.sort.Sorter;

import java.util.Comparator;

import static toko.testkit.T.assertTrue;

public class SorterIsSortedTest {
    public static void testIsSortedTerimaElemenKembar() {
        Integer[] a = {1, 2, 2, 3};
        assertTrue(Sorter.isSorted(a, Comparator.naturalOrder()), "array terurut dengan elemen kembar harus true");
    }

    public static void testIsSortedTolakArrayTerbalik() {
        Integer[] a = {5, 2};
        assertTrue(!Sorter.isSorted(a, Comparator.naturalOrder()), "array terbalik harus false");
    }
}
