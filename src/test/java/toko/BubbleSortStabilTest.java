package toko;

import toko.sort.Sorter;

import java.util.Comparator;

import static toko.testkit.T.assertEquals;

public class BubbleSortStabilTest {
    private record Pasangan(int nilai, String label) {}

    public static void testBubbleSortStabil() {
        Pasangan[] data = {
                new Pasangan(2, "awal"),
                new Pasangan(1, "kecil"),
                new Pasangan(2, "akhir")
        };
        Sorter.bubbleSort(data, Comparator.comparingInt(Pasangan::nilai));
        assertEquals(1, data[0].nilai());
        assertEquals("awal", data[1].label());
        assertEquals("akhir", data[2].label());
    }

    public static void testBubbleSortElemenSetaraTidakTertukar() {
        Pasangan[] data = {
                new Pasangan(1, "pertama"),
                new Pasangan(1, "kedua"),
                new Pasangan(2, "ketiga")
        };
        Sorter.bubbleSort(data, Comparator.comparingInt(Pasangan::nilai));
        assertEquals("pertama", data[0].label());
        assertEquals("kedua", data[1].label());
        assertEquals("ketiga", data[2].label());
    }
}
