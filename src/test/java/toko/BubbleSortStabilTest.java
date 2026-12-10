package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;

import static toko.testkit.T.assertEquals;

/** Regresi issue #123: bubbleSort harus stabil dan menaik (sanggahan PR #182). */
public class BubbleSortStabilTest {
    /** Bandingkan hanya huruf pertama; angka di belakang menandai urutan asli. */
    private static final Comparator<String> HURUF_PERTAMA =
            Comparator.comparing((String s) -> s.charAt(0));

    public static void testBubbleSortStabilKunciSama() {
        String[] a = {"b1", "a1", "b2", "a2"};
        Sorter.bubbleSort(a, HURUF_PERTAMA);
        assertEquals("[a1, a2, b1, b2]", Arrays.toString(a));
    }

    public static void testBubbleSortSemuaSamaTidakBertukar() {
        String[] a = {"x1", "x2", "x3"};
        Sorter.bubbleSort(a, HURUF_PERTAMA);
        assertEquals("[x1, x2, x3]", Arrays.toString(a));
    }
}
