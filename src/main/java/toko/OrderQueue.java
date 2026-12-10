package toko;

import toko.ds.MyQueue;

/** Antrian struk yang menunggu dilayani (FIFO). */
public class OrderQueue {
    private final MyQueue<String> pending = new MyQueue<>();

    public void submit(Cart cart, Catalog catalog) {
        for (String sku : cart.lines().keys()) {
            int qty = cart.lines().get(sku);
            if (qty <= 0) continue;
            Item item = catalog.find(sku);
            if (item.stock() < qty) {
                throw new IllegalArgumentException("stok tidak cukup: " + sku);
            }
        }
        String receipt = Receipt.render(cart, catalog);
        for (String sku : cart.lines().keys()) {
            int qty = cart.lines().get(sku);
            if (qty > 0) {
                catalog.reduceStock(sku, qty);
            }
        }
        pending.enqueue(receipt);
    }

    public String serve() {
        return pending.dequeue();
    }

    public int waiting() {
        return pending.size();
    }
}