package toko;

import java.util.NoSuchElementException;
import static toko.testkit.T.assertEquals;

public class CatalogRemoveTest {
    public static void testHapusBarangAdaMengembalikanTrue() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 10));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 20));

        boolean removed = catalog.remove("A1");
        assertEquals(true, removed);
        assertEquals(1, catalog.size());

        boolean notFound = false;
        try {
            catalog.find("A1");
        } catch (NoSuchElementException e) {
            notFound = true;
        }
        assertEquals(true, notFound);
    }

    public static void testHapusBarangTidakAdaMengembalikanFalse() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 10));

        boolean removed = catalog.remove("Z9");
        assertEquals(false, removed);
        assertEquals(1, catalog.size());
    }

    public static void testHapusBarangTengahBucketTidakMenghapusBarangLain() {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 10));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 20));
        catalog.add(new Item("C3", "Gula 1kg", 17500, 25));

        assertEquals(true, catalog.remove("B2"));
        assertEquals(2, catalog.size());
        assertEquals("A1", catalog.find("A1").sku());
        assertEquals("C3", catalog.find("C3").sku());
    }
}