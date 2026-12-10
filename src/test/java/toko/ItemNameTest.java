package toko;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class ItemNameTest {
    public static void testNamaBeraksenRoundTripDenganCharsetConsole() throws IOException {
        String name = "Kopi Arabika \u00C7";
        Charset charset = Charset.forName("Cp437");
        assertTrue(!name.equals(new String(name.getBytes(charset), StandardCharsets.UTF_8)),
            "input Cp437 tidak boleh didekode sebagai UTF-8");

        assertEquals(name, Main.terminalInput(
            new ByteArrayInputStream(name.getBytes(charset)), charset).readLine());

        Catalog catalog = new Catalog();
        catalog.add(new Item("K1", name, 32050, 5));
        Cart cart = new Cart(catalog);
        cart.add("K1", 1);

        String receipt = Receipt.render(cart, catalog);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream output = Main.terminalOutput(bytes, charset);
        output.print(receipt);
        output.flush();

        assertTrue(receipt.contains(name), "nama barang beraksen tidak ada di struk");
        assertTrue(!Arrays.equals(receipt.getBytes(Charset.forName("Cp1252")), receipt.getBytes(charset)),
            "output Cp1252 tidak cocok dengan terminal Cp437");
        assertTrue(Arrays.equals(receipt.getBytes(charset), bytes.toByteArray()),
            "struk harus ditulis dalam charset console");
        assertEquals(StandardCharsets.UTF_8, Main.terminalCharset(null));
    }
}
