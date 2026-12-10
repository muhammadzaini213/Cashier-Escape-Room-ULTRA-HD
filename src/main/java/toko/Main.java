package toko;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Aplikasi kasir terminal berbasis menu angka. Output ASCII, pemisah baris "\n". */
public class Main {
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_CYAN = "\u001B[36m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED = "\u001B[31m";

    public static void main(String[] args) throws IOException {
        run(new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)), System.out);
    }

    static void run(BufferedReader in, PrintStream out) throws IOException {
        run(in, out, shouldUseColor(out == System.out && System.console() != null, System.getenv("NO_COLOR")));
    }

    static void run(BufferedReader in, PrintStream out, boolean color) throws IOException {
        Catalog catalog = new Catalog();
        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 30));
        catalog.add(new Item("C3", "Gula 1kg", 17500, 25));
        catalog.add(new Item("D4", "Kopi 200g", 32050, 10));
        Cart cart = new Cart(catalog);
        OrderQueue orders = new OrderQueue();

        while (true) {
            out.print("\n" + style("=== KASIR TOKO ===", ANSI_CYAN, color) + "\n");
            out.print("Keranjang: " + cart.lines().size() + " baris | Antrian: " + orders.waiting() + "\n");
            out.print(style("1. Lihat katalog\n2. Tambah barang ke keranjang\n3. Hapus barang dari keranjang\n"
                + "4. Undo\n5. Atur diskon\n6. Lihat struk\n7. Checkout\n8. Layani antrian\n0. Keluar\n",
                ANSI_CYAN, color));
            String line = ask(in, out, "Pilih: ", color);
            if (line == null) return;
            try {
                switch (parse(line)) {
                    case 1 -> showCatalog(out, catalog.sortedByPrice(), color);
                    case 2 -> addToCart(in, out, catalog, cart, color);
                    case 3 -> removeFromCart(in, out, catalog, cart, color);
                    case 4 -> {
                        boolean undone = cart.undo();
                        out.print(style(undone ? "Dibatalkan.\n" : "Tidak ada riwayat.\n",
                            undone ? ANSI_GREEN : ANSI_YELLOW, color));
                    }
                    case 5 -> {
                        String s = ask(in, out, "Diskon (0-100 persen): ", color);
                        if (s == null) return;
                        cart.setDiscountPercent(parse(s));
                    }
                    case 6 -> out.print(Receipt.render(cart, catalog));
                    case 7 -> {
                        if (cart.lines().size() == 0) {
                            out.print(style("Keranjang kosong.\n", ANSI_YELLOW, color));
                        } else {
                            orders.submit(cart, catalog);
                            cart = new Cart(catalog);
                            out.print(style("Struk masuk antrian (" + orders.waiting() + " menunggu).\n",
                                ANSI_GREEN, color));
                        }
                    }
                    case 8 -> out.print(orders.waiting() == 0
                        ? style("Antrian kosong.\n", ANSI_YELLOW, color) : orders.serve());
                    case 0 -> {
                        return;
                    }
                    default -> out.print(style("Pilihan tidak valid.\n", ANSI_RED, color));
                }
            } catch (RuntimeException e) {
                out.print(style("Error: " + e.getMessage() + "\n", ANSI_RED, color));
            }
        }
    }

    static boolean shouldUseColor(boolean hasConsole, String noColor) {
        return hasConsole && (noColor == null || noColor.isEmpty());
    }

    private static String style(String text, String color, boolean enabled) {
        return enabled ? color + text + ANSI_RESET : text;
    }

    private static void showCatalog(PrintStream out, List<Item> items, boolean color) {
        if (items.isEmpty()) {
            out.print(style("Katalog kosong.\n", ANSI_YELLOW, color));
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            Item it = items.get(i);
            out.print((i + 1) + ". " + it.sku() + " " + it.name() + " " + Money.format(it.price()) + "\n");
        }
    }

    private static void addToCart(BufferedReader in, PrintStream out, Catalog catalog, Cart cart, boolean color)
            throws IOException {
        List<Item> items = catalog.sortedByPrice();
        showCatalog(out, items, color);
        if (items.isEmpty()) return;
        String n = ask(in, out, "Nomor barang (0 batal): ", color);
        if (n == null) return;
        int idx = parse(n);
        if (idx == 0) return;
        if (idx < 1 || idx > items.size()) {
            out.print(style("Nomor tidak valid.\n", ANSI_RED, color));
            return;
        }
        String q = ask(in, out, "Jumlah: ", color);
        if (q == null) return;
        cart.add(items.get(idx - 1).sku(), parse(q));
        out.print(style("Ditambahkan.\n", ANSI_GREEN, color));
    }

    private static void removeFromCart(BufferedReader in, PrintStream out, Catalog catalog, Cart cart, boolean color)
            throws IOException {
        List<String> skus = cart.lines().keys();
        if (skus.isEmpty()) {
            out.print(style("Keranjang kosong.\n", ANSI_YELLOW, color));
            return;
        }
        for (int i = 0; i < skus.size(); i++) {
            String sku = skus.get(i);
            out.print((i + 1) + ". " + catalog.find(sku).name() + " x " + cart.lines().get(sku) + "\n");
        }
        String n = ask(in, out, "Nomor baris (0 batal): ", color);
        if (n == null) return;
        int idx = parse(n);
        if (idx == 0) return;
        if (idx < 1 || idx > skus.size()) {
            out.print(style("Nomor tidak valid.\n", ANSI_RED, color));
            return;
        }
        cart.remove(skus.get(idx - 1));
        out.print(style("Dihapus.\n", ANSI_GREEN, color));
    }

    private static String ask(BufferedReader in, PrintStream out, String label, boolean color) throws IOException {
        out.print(style(label, ANSI_YELLOW, color));
        out.flush();
        return in.readLine();
    }

    private static int parse(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }
}
