package toko;

import java.util.List;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class CartUndoZeroLineTest {
    private static Catalog catalog() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        c.add(new Item("B2", "Minyak", 17500, 5));
        return c;
    }

    public static void testUndoTambahHapusBarisNolDariKeranjang() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        assertTrue(cart.undo(), "undo seharusnya mengembalikan true");
        assertEquals(List.of(), cart.lines().keys());
        assertEquals(null, cart.lines().get("A1"));
    }

    public static void testUndoTambahTidakTampilDiStruk() {
        Catalog cat = catalog();
        Cart cart = new Cart(cat);
        cart.add("A1", 2);
        cart.undo();
        String struk = Receipt.render(cart, cat);
        assertTrue(!struk.contains("A1"), "struk tidak boleh menampilkan barang dengan jumlah 0");
        assertTrue(!struk.contains("Beras"), "struk tidak boleh menampilkan barang yang sudah dibatalkan");
    }

    public static void testUndoSebagianTetapMenjagaBaris() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.add("A1", 1);
        cart.undo();
        assertEquals(List.of("A1"), cart.lines().keys());
        assertEquals(2, cart.lines().get("A1"));
    }
}
