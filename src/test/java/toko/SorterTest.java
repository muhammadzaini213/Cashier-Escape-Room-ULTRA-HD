package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;

import static toko.testkit.T.assertEquals;

public class SorterTest {
    public static void testMergeSortAngka() {
        Integer[] a = {5, 2, 9, 1, 7};
        Sorter.mergeSort(a, Comparator.naturalOrder());
        assertEquals("[1, 2, 5, 7, 9]", Arrays.toString(a));
    }

    public static void testBubbleSortAngka() {
        Integer[] a = {3, 1, 2};
        Sorter.bubbleSort(a, Comparator.naturalOrder());
        assertEquals("[1, 2, 3]", Arrays.toString(a));
    }

    public static void testBubbleSortStabilUntukNilaiSama() {
        Item pertama = new Item("A1", "Pertama", 1000, 1);
        Item kedua = new Item("B2", "Kedua", 1000, 1);
        Item ketiga = new Item("C3", "Ketiga", 2000, 1);
        Item[] a = {pertama, kedua, ketiga};
        Sorter.bubbleSort(a, Comparator.comparingLong(Item::price));
        assertEquals("A1", a[0].sku());
        assertEquals("B2", a[1].sku());
        assertEquals("C3", a[2].sku());
    }
}
