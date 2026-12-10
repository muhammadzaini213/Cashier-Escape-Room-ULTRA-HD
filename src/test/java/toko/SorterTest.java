package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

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

    public static void testCatalogUrutanHargaSamaStabilBerdasarkanSku() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("C3", "Gula 1kg", 17500, 25));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 30));
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));

        List<Item> sorted = catalog.sortedByPrice();
        assertEquals("B2", sorted.get(0).sku());
        assertEquals("C3", sorted.get(1).sku());
        assertEquals("A1", sorted.get(2).sku());
    }
}