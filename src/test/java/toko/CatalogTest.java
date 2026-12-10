package toko;

import static toko.testkit.T.assertEquals;

public class CatalogTest {
    public static void testRemoveMengembalikanBooleanSesuaiKeberadaan() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras", 68000, 5));
        assertEquals(true, catalog.remove("A1"));
        assertEquals(false, catalog.remove("A1"));
    }
}