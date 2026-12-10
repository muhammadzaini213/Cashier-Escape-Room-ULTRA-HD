package toko;

import static toko.testkit.T.assertEquals;

public class CartUndoZeroTest {
    private static Catalog catalog() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        c.add(new Item("B2", "Minyak", 17500, 5));
        return c;
    }

    public static void testUndoTambahMenghapusBarisBerjumlahNol() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.undo();
        assertEquals(0, cart.lines().keys().size());
        assertEquals(null, cart.lines().get("A1"));
    }

    public static void testUndoTambahKeduaHanyaMengurangiSebagian() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.add("A1", 3);
        cart.undo();
        assertEquals(1, cart.lines().keys().size());
        assertEquals(2, cart.lines().get("A1"));
    }

    public static void testUndoRemoveMengembalikanJumlahAsli() {
        Cart cart = new Cart(catalog());
        cart.add("A1", 2);
        cart.remove("A1");
        cart.undo();
        assertEquals(2, cart.lines().get("A1"));
    }
}
