package toko;

import java.time.LocalDate;
import java.time.format.DecimalStyle;
import java.time.format.DateTimeFormatter;

/** Mencetak struk sebagai teks ASCII dengan pemisah baris "\n". */
public final class Receipt {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy").withDecimalStyle(DecimalStyle.STANDARD);

    private Receipt() {}

    public static String render(Cart cart, Catalog catalog) {
        return render(cart, catalog, LocalDate.now());
    }

    static String render(Cart cart, Catalog catalog, LocalDate date) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== STRUK TOKO ===\n");
        sb.append("Tanggal: ").append(date.format(DATE_FORMAT)).append('\n');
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
