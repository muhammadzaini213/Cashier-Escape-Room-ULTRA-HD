package toko;

import toko.ds.AvlMap;

import java.time.LocalDateTime;

import static toko.testkit.T.assertTrue;

public class ReceiptTest {
    public static void testStrukMemuatTanggal() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        Cart cart = new Cart(catalog);
        cart.add("A1", 1);
        String struk = Receipt.render(cart, catalog, LocalDateTime.of(2026, 12, 10, 9, 50));
        assertTrue(struk.contains("Tanggal: 2026-12-10 09:50\n"), "tanggal tidak ada di struk:\n" + struk);
    }

    public static void testStrukTanpaWaktuTetapBisaDibuat() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        Cart cart = new Cart(catalog);
        cart.add("A1", 1);
        assertTrue(Receipt.render(cart, catalog).startsWith("=== STRUK TOKO ===\nTanggal: "), "format struk default");
    }
}
