package toko;

import static toko.testkit.T.assertEquals;

public class CheckoutStockTest {
    public static void testCheckoutMengurangiStok() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        Cart cart = new Cart(catalog);
        cart.add("A1", 3);

        OrderQueue orders = new OrderQueue();
        orders.submit(cart, catalog);

        assertEquals(17, catalog.find("A1").stock());
    }
}