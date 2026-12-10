
package toko;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Aplikasi kasir terminal berbasis menu angka. */
public class Main {

    public static void main(String[] args) throws IOException {
        run(
            new BufferedReader(
                new InputStreamReader(System.in, StandardCharsets.UTF_8)
            ),
            System.out
        );
    }

    static void run(BufferedReader in, PrintStream out) throws IOException {
        Catalog catalog = new Catalog();

        catalog.add(new Item("A1", "Beras 5kg", 68000, 20));
        catalog.add(new Item("B2", "Minyak 1L", 17500, 30));
        catalog.add(new Item("C3", "Gula 1kg", 17500, 25));
        catalog.add(new Item("D4", "Kopi 200g", 32050, 10));

        Cart cart = new Cart(catalog);
        OrderQueue orders = new OrderQueue();

        while (true) {
            out.print("\n=== KASIR TOKO ===\n");
            out.print("Keranjang: " + cart.lines().size()
                    + " baris | Antrian: " + orders.waiting() + "\n");

            out.print("1. Lihat katalog\n");
            out.print("2. Tambah barang ke keranjang\n");
            out.print("3. Hapus barang dari keranjang\n");
            out.print("4. Undo\n");
            out.print("5. Atur diskon\n");
            out.print("6. Lihat struk\n");
            out.print("7. Checkout\n");
            out.print("8. Layani antrian\n");
            out.print("0. Keluar\n");

            String line = ask(in, out, "Pilih: ");

            if (line == null) return;

            // FITUR BARU: HELP COMMAND
            if (line.trim().equalsIgnoreCase("help")
                    || line.trim().equalsIgnoreCase("bantuan")) {
                showHelp(out);
                continue;
            }

            try {
                switch (parse(line)) {

                    case 1 ->
                        showCatalog(out, catalog.sortedByPrice());

                    case 2 ->
                        addToCart(in, out, catalog, cart);

                    case 3 ->
                        removeFromCart(in, out, catalog, cart);

                    case 4 ->
                        out.print(cart.undo()
                                ? "Dibatalkan.\n"
                                : "Tidak ada riwayat.\n");

                    case 5 -> {
                        String s = ask(in, out, "Diskon (0-100 persen): ");
                        if (s == null) return;
                        cart.setDiscountPercent(parse(s));
                    }

                    case 6 ->
                        out.print(Receipt.render(cart, catalog));

                    case 7 -> {
                        if (cart.lines().size() == 0) {
                            out.print("Keranjang kosong.\n");
                        } else {
                            orders.submit(cart, catalog);
                            cart = new Cart(catalog);
                            out.print("Struk masuk antrian ("
                                    + orders.waiting() + " menunggu).\n");
                        }
                    }

                    case 8 ->
                        out.print(orders.waiting() == 0
                                ? "Antrian kosong.\n"
                                : orders.serve());

                    case 0 -> {
                        return;
                    }

                    default ->
                        out.print("Pilihan tidak valid.\n");
                }

            } catch (RuntimeException e) {
                out.print("Error: " + e.getMessage() + "\n");
            }
        }
    }

    // METHOD BARU UNTUK MENAMPILKAN BANTUAN
    private static void showHelp(PrintStream out) {
        out.print("\n=== BANTUAN KASIR TOKO ===\n");
        out.print("Daftar perintah yang tersedia:\n\n");

        out.print("1. Lihat katalog barang\n");
        out.print("   Menampilkan semua barang dan harganya.\n\n");

        out.print("2. Tambah barang ke keranjang\n");
        out.print("   Memasukkan barang dan jumlah pembelian.\n\n");

        out.print("3. Hapus barang dari keranjang\n");
        out.print("   Menghapus barang yang sudah dipilih.\n\n");

        out.print("4. Undo\n");
        out.print("   Membatalkan perubahan keranjang terakhir.\n\n");

        out.print("5. Atur diskon\n");
        out.print("   Mengatur diskon dalam persentase.\n\n");

        out.print("6. Lihat struk\n");
        out.print("   Menampilkan rincian belanja.\n\n");

        out.print("7. Checkout\n");
        out.print("   Menyelesaikan transaksi dan memasukkan struk ke antrian.\n\n");

        out.print("8. Layani antrian\n");
        out.print("   Memproses transaksi dalam antrian.\n\n");

        out.print("0. Keluar\n");
        out.print("   Menutup aplikasi kasir.\n\n");

        out.print("Ketik 'help' atau 'bantuan' untuk membuka panduan ini.\n");
        out.print("==========================\n");
    }

    private static void showCatalog(PrintStream out, List<Item> items) {
        if (items.isEmpty()) {
            out.print("Katalog kosong.\n");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            Item it = items.get(i);
            out.print((i + 1) + ". " + it.sku() + " "
                    + it.name() + " " + Money.format(it.price()) + "\n");
        }
    }

    private static void addToCart(
            BufferedReader in, PrintStream out,
            Catalog catalog, Cart cart) throws IOException {

        List<Item> items = catalog.sortedByPrice();
        showCatalog(out, items);

        if (items.isEmpty()) return;

        String n = ask(in, out, "Nomor barang (0 batal): ");
        if (n == null) return;

        int idx = parse(n);
        if (idx == 0) return;

        if (idx < 1 || idx > items.size()) {
            out.print("Nomor tidak valid.\n");
            return;
        }

        String q = ask(in, out, "Jumlah: ");
        if (q == null) return;

        cart.add(items.get(idx - 1).sku(), parse(q));
        out.print("Ditambahkan.\n");
    }

    private static void removeFromCart(
            BufferedReader in, PrintStream out,
            Catalog catalog, Cart cart) throws IOException {

        List<String> skus = cart.lines().keys();

        if (skus.isEmpty()) {
            out.print("Keranjang kosong.\n");
            return;
        }

        for (int i = 0; i < skus.size(); i++) {
            String sku = skus.get(i);
            out.print((i + 1) + ". " + catalog.find(sku).name()
                    + " x " + cart.lines().get(sku) + "\n");
        }

        String n = ask(in, out, "Nomor baris (0 batal): ");
        if (n == null) return;

        int idx = parse(n);
        if (idx == 0) return;

        if (idx < 1 || idx > skus.size()) {
            out.print("Nomor tidak valid.\n");
            return;
        }

        cart.remove(skus.get(idx - 1));
        out.print("Dihapus.\n");
    }

    private static String ask(
            BufferedReader in, PrintStream out, String label)
            throws IOException {

        out.print(label);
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