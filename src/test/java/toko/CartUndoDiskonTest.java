package toko;

import static toko.testkit.T.assertEquals;

public class CartUndoDiskonTest {
    private static Cart cart() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        Cart cart = new Cart(c);
        cart.add("A1", 2);
        return cart;
    }

    public static void testUndoMengembalikanDiskonSebelumnya() {
        Cart cart = cart();
        cart.setDiscountPercent(10);
        cart.undo();
        assertEquals(136000L, cart.total());
    }

    public static void testUndoDiskonBerlapisKembaliKeNilaiSebelumnya() {
        Cart cart = cart();
        cart.setDiscountPercent(10);
        cart.setDiscountPercent(50);
        cart.undo();
        assertEquals(122400L, cart.total());
    }

    public static void testUndoDiskonTidakMenyentuhBaris() {
        Cart cart = cart();
        cart.setDiscountPercent(10);
        cart.undo();
        assertEquals(2, cart.lines().get("A1"));
    }
}
