package toko;

import static toko.testkit.T.assertEquals;

public class CheckoutStockTest {
    public static void testStokBerkurangSetelahCheckout() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 30));

        Cart cart = new Cart(catalog);
        cart.add("A1", 3);
        cart.add("B2", 5);

        OrderQueue orders = new OrderQueue();
        orders.submit(cart, catalog);

        assertEquals(17, catalog.find("A1").stock());
        assertEquals(25, catalog.find("B2").stock());
        assertEquals(1, orders.waiting());
    }

    public static void testCheckoutStokKurangTidakMengubahStok() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 5));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 2));

        Cart cart = new Cart(catalog);
        cart.add("A1", 2);
        cart.add("B2", 4);

        OrderQueue orders = new OrderQueue();
        boolean ditolak = false;
        try {
            orders.submit(cart, catalog);
        } catch (IllegalArgumentException e) {
            ditolak = true;
        }

        assertEquals(true, ditolak);
        assertEquals(5, catalog.find("A1").stock());
        assertEquals(2, catalog.find("B2").stock());
        assertEquals(0, orders.waiting());
    }
}