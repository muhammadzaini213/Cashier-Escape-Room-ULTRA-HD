package toko;

import toko.ds.MyHashMap;
import toko.ds.MyMap;
import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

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

    /** Mengurangi stok barang; gagal bila jumlah tidak valid atau stok tidak mencukupi. */
    public Item reduceStock(String sku, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty harus positif");
        Item item = find(sku);
        if (item.stock() < qty) {
            throw new IllegalStateException("stok tidak cukup untuk " + sku + ": tersisa " + item.stock());
        }
        Item sisa = new Item(item.sku(), item.name(), item.price(), item.stock() - qty);
        items.put(sku, sisa);
        return sisa;
    }

    public int size() {
        return items.size();
    }

    /** Barang diurutkan menaik berdasarkan harga. */
    public List<Item> sortedByPrice() {
        List<String> skus = items.keys();
        Item[] arr = new Item[skus.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = items.get(skus.get(i));
        Sorter.mergeSort(arr, Comparator.comparingLong(Item::price));
        return Arrays.asList(arr);
    }
}
