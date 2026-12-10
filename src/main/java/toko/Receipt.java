package toko;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Mencetak struk sebagai teks ASCII dengan pemisah baris "\n". */
public final class Receipt {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Receipt() {}

    public static String render(Cart cart, Catalog catalog) {
        return render(cart, catalog, LocalDateTime.now());
    }

    /** Struk dengan waktu yang diberikan; memudahkan tes. */
    public static String render(Cart cart, Catalog catalog, LocalDateTime at) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STRUK TOKO ===\n");
        sb.append("Tanggal: ").append(at.format(FORMAT)).append('\n');
        for (String sku : cart.lines().keys()) {
            int qty = cart.lines().get(sku);
            Item it = catalog.find(sku);
            sb.append(sku).append(' ').append(it.name()).append(' ')
              .append(qty).append(" x ").append(Money.format(it.price()))
              .append(" = ").append(Money.format(it.price() * qty)).append('\n');
        }
        sb.append("Subtotal: ").append(Money.format(cart.subtotal())).append('\n');
        sb.append("TOTAL: ").append(Money.format(cart.total())).append('\n');
        return sb.toString();
    }
}
