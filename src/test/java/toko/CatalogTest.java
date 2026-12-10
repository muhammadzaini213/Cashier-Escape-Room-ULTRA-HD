package toko;

import static toko.testkit.T.assertEquals;

public class CatalogTest {
    public static void testRemoveReturnsTrueWhenItemExists() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras", 68000, 5));

        assertEquals(true, catalog.remove("A1"));
    }

    public static void testRemoveReturnsFalseWhenItemDoesNotExist() {
        Catalog catalog = new Catalog();

        assertEquals(false, catalog.remove("A1"));
    }
}
