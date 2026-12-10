package toko;

import java.time.LocalDate;

import static toko.testkit.T.assertTrue;

public class ReceiptTest {
    public static void testIncludesFormattedDateAfterTitle() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras", 68000, 5));
        Cart cart = new Cart(catalog);
        cart.add("A1", 1);

        String receipt = Receipt.render(cart, catalog);

        assertTrue(receipt.matches("(?s)^=== STRUK TOKO ===\\nTanggal: \\d{2}-\\d{2}-\\d{4}\\n.*"),
                "tanggal struk harus memakai format dd-MM-yyyy setelah judul");
    }

    public static void testFormatsProvidedDate() {
        Catalog catalog = new Catalog();
        Cart cart = new Cart(catalog);

        String receipt = Receipt.render(cart, catalog, LocalDate.of(2026, 12, 10));

        assertTrue(receipt.startsWith("=== STRUK TOKO ===\nTanggal: 10-12-2026\n"),
                "tanggal struk harus diformat dd-MM-yyyy");
    }
}
