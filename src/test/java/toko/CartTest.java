package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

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

    public static void testUndoTambahMenghapusBarisNol() {
        Catalog cat = catalog();
        Cart cart = new Cart(cat);
        cart.add("A1", 2);
        cart.undo();
        assertEquals(0, cart.lines().size());
        assertEquals(null, cart.lines().get("A1"));
        assertTrue(!Receipt.render(cart, cat).contains("A1"), "struk tidak boleh memuat baris berjumlah 0");
    }
}
