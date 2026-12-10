package toko;

import java.util.NoSuchElementException;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertThrows;

public class CartTest {
    private static Catalog catalog() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        c.add(new Item("B2", "Minyak", 17500, 5));
        return c;
    }

    public static void testTotalTanpaDiskon() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.add("B2", 1);
        assertEquals(153500L, cart.total());
    }

    public static void testUndoTambah() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.undo();
        assertEquals(0L, cart.subtotal());
    }

    public static void testTambahNolTidakMengubahKeranjangAtauRiwayat() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 0);
        assertEquals(0, cart.lines().size());
        assertEquals(0L, cart.subtotal());
        assertThrows(NoSuchElementException.class, cart::undo);
    }

    public static void testJumlahNegatifTetapDitolak() {
        assertThrows(IllegalArgumentException.class, () -> new Cart(catalog()).add("A1", -1));
    }
}
