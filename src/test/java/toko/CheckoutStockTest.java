package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertThrows;

public class CheckoutStockTest {
    private static Catalog catalog() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 20));
        c.add(new Item("B2", "Minyak", 17500, 30));
        return c;
    }

    public static void testCheckoutMengurangiStok() {
        Catalog c = catalog();
        Cart cart = new Cart(c);
        cart.add("A1", 2);
        cart.add("B2", 1);
        new OrderQueue().submit(cart, c);
        assertEquals(18, c.find("A1").stock());
        assertEquals(29, c.find("B2").stock());
    }

    public static void testCheckoutStokTepatHabis() {
        Catalog c = catalog();
        Cart cart = new Cart(c);
        cart.add("A1", 20);
        new OrderQueue().submit(cart, c);
        assertEquals(0, c.find("A1").stock());
    }

    public static void testCheckoutStokKurangDitolak() {
        Catalog c = catalog();
        Cart cart = new Cart(c);
        cart.add("A1", 21);
        OrderQueue orders = new OrderQueue();
        assertThrows(IllegalStateException.class, () -> orders.submit(cart, c));
        assertEquals(20, c.find("A1").stock());
        assertEquals(0, orders.waiting());
    }

    public static void testCheckoutStokKurangTidakMengurangiBarisLain() {
        Catalog c = catalog();
        Cart cart = new Cart(c);
        cart.add("A1", 2);
        cart.add("B2", 31);
        OrderQueue orders = new OrderQueue();
        assertThrows(IllegalStateException.class, () -> orders.submit(cart, c));
        assertEquals(20, c.find("A1").stock());
        assertEquals(30, c.find("B2").stock());
        assertEquals(0, orders.waiting());
    }
}
