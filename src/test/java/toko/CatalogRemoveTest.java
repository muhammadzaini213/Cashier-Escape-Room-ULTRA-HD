package toko;

import static toko.testkit.T.assertEquals;

public class CatalogRemoveTest {
    public static void testRemoveBarangAdaMengembalikanTrue() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        assertEquals(true, c.remove("A1"));
    }

    public static void testRemoveBarangTidakAdaMengembalikanFalse() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        assertEquals(false, c.remove("Z9"));
    }
}