package toko;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class MainOutputColorTest {
    private static String jalankan(String input, boolean color) throws Exception {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buf, true, StandardCharsets.UTF_8);
        Main.run(new BufferedReader(new StringReader(input)), out, color);
        return buf.toString(StandardCharsets.UTF_8);
    }

    private static String jalankanDefault(String input) throws Exception {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buf, true, StandardCharsets.UTF_8);
        Main.run(new BufferedReader(new StringReader(input)), out);
        return buf.toString(StandardCharsets.UTF_8);
    }

    public static void testOutputInteraktifMemakaiWarnaBerdasarkanPeran() throws Exception {
        String out = jalankan("2\n1\n1\nabc\n0\n", true);
        assertTrue(out.contains("\u001B[36m=== KASIR TOKO ===\u001B[0m"), "judul harus diberi aksen warna");
        assertTrue(out.contains("\u001B[33mPilih: \u001B[0m"), "prompt harus diberi warna");
        assertTrue(out.contains("\u001B[32mDitambahkan.\n"), "pesan sukses harus berwarna hijau");
        assertTrue(out.contains("\u001B[31mPilihan tidak valid.\n"), "pesan error harus berwarna merah");
    }

    public static void testOutputPlainTetapTanpaWarnaSaatNonInteraktif() throws Exception {
        String out = jalankanDefault("0\n");
        assertTrue(!out.contains("\u001B["), "output yang tidak interaktif tidak boleh berisi kode warna");
        assertTrue(out.contains("=== KASIR TOKO ==="), "teks menu harus tetap terbaca");
    }

    public static void testWarnaTidakMengubahTeksYangDitampilkan() throws Exception {
        String input = "2\n1\n1\n0\n";
        assertEquals(jalankan(input, false), jalankan(input, true).replaceAll("\u001B\\[[0-9;]*m", ""));
    }

    public static void testWarnaDinonaktifkanOlehNoColor() {
        assertTrue(!Main.shouldUseColor(true, "1"), "NO_COLOR harus menonaktifkan warna");
        assertTrue(!Main.shouldUseColor(false, null), "console yang tidak interaktif harus tanpa warna");
        assertTrue(Main.shouldUseColor(true, null), "console interaktif memakai warna secara default");
    }
}
