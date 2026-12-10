package toko;

import toko.ds.MyQueue;

import java.util.List;

/** Antrian struk yang menunggu dilayani (FIFO). */
public class OrderQueue {
    private final MyQueue<String> pending = new MyQueue<>();

    public void submit(Cart cart, Catalog catalog) {
        List<String> skus = cart.lines().keys();
        // Validasi seluruh baris lebih dulu supaya stok tidak berkurang sebagian
        // ketika checkout ditolak karena salah satu barang kurang.
        for (String sku : skus) {
            Item item = catalog.find(sku);
            int qty = cart.lines().get(sku);
            if (item.stock() < qty) {
                throw new IllegalStateException("stok tidak cukup untuk " + sku + ": tersisa " + item.stock());
            }
        }
        for (String sku : skus) {
            catalog.reduceStock(sku, cart.lines().get(sku));
        }
        pending.enqueue(Receipt.render(cart, catalog));
    }

    public String serve() {
        return pending.dequeue();
    }

    public int waiting() {
        return pending.size();
    }
}
