package toko;

import toko.ds.MyQueue;

/** Antrian struk yang menunggu dilayani (FIFO). */
public class OrderQueue {
    private final MyQueue<String> pending = new MyQueue<>();

    public void submit(Cart cart, Catalog catalog) {
        for (String sku : cart.lines().keys()) {
            int qty = cart.lines().get(sku);
            Item item = catalog.find(sku);
            if (item.stock() < qty) {
                throw new IllegalArgumentException("stok tidak cukup: " + sku);
            }
            catalog.add(new Item(item.sku(), item.name(), item.price(), item.stock() - qty));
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