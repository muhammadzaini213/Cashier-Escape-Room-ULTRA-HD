package toko;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import toko.ds.MyHashMap;
import toko.ds.MyMap;
import toko.sort.Sorter;

/** Katalog barang, diindeks per SKU. */
public class Catalog {
    private final MyMap<String, Item> items = new MyHashMap<>();

    public void add(Item item) {
        items.put(item.sku(), item);
    }

    public Item find(String sku) {
        Item i = items.get(sku);
        if (i == null) throw new NoSuchElementException("SKU tidak ada: " + sku);
        return i;
    }

    public boolean remove(String sku) {
        return items.remove(sku) == null;
    }

    public int size() {
        return items.size();
    }

    /**
     * Barang diurutkan menaik berdasarkan harga.
     *
     * <p>Menggunakan Merge Sort dibanding Quick Sort karena:
     * <ul>
     *   <li><b>Stabil (Stable Sort):</b> Barang dengan harga yang sama tetap mempertahankan urutan relatifnya.</li>
     *   <li><b>Kompleksitas Terjamin:</b> Selalu O(n log n) pada semua kasus (termasuk worst-case), sedangkan Quick Sort bisa jatuh ke O(n^2).</li>
     * </ul>
     */
    public List<Item> sortedByPrice() {
        List<String> skus = items.keys();
        Item[] arr = new Item[skus.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = items.get(skus.get(i));
        Sorter.mergeSort(arr, Comparator.comparingLong(Item::price));
        return Arrays.asList(arr);
    }
}