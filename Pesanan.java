import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pesanan {
    private ArrayList<MenuItem> itemPesanan;
    private Diskon diskonAktif; 
    private static int counter = 0; 

    public Diskon getDiskonAktif() {
    return diskonAktif;
}

    public Pesanan() {
        this.itemPesanan = new ArrayList<>();
        this.diskonAktif = null;
        counter++;
    }

    public void tambahItem(MenuItem item) {
        if (item instanceof Diskon) {
            this.diskonAktif = (Diskon) item; 
            System.out.println("Diskon " + item.getNama() + " berhasil diterapkan.");
        } else {
            itemPesanan.add(item);
        }
    }

    public double hitungTotal() {
        double subTotal = 0;
        for (MenuItem item : itemPesanan) {
            subTotal += item.getHarga();
        }

        double totalAkhir = subTotal;
        if (diskonAktif != null) {
            totalAkhir = subTotal * (1 - diskonAktif.getPersentaseDiskon());
        }
        return totalAkhir;
    }

    // Metode untuk menampilkan struk (I/O ke Console)
    public void tampilkanStruk() {
        DecimalFormat formatter = new DecimalFormat("#,###.00");
        
        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        System.out.println("ID Pesanan: #" + counter);
        System.out.println("Tanggal: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        System.out.println("--------------------------------------");
        
        double subTotal = 0;
        for (MenuItem item : itemPesanan) {
            System.out.printf("%-25s Rp%s\n", item.getNama(), formatter.format(item.getHarga()));
            subTotal += item.getHarga();
        }

        System.out.println("--------------------------------------");
        System.out.printf("%-25s Rp%s\n", "Subtotal", formatter.format(subTotal));

        if (diskonAktif != null) {
            double potongan = subTotal * diskonAktif.getPersentaseDiskon();
            System.out.printf("%-25s -Rp%s\n", "Diskon (" + diskonAktif.getNama() + ")", formatter.format(potongan));
        }

        double totalBayar = hitungTotal();
        System.out.println("======================================");
        System.out.printf("%-25s **Rp%s**\n", "TOTAL BAYAR", formatter.format(totalBayar));
        System.out.println("======================================");
    }
    
    // Operasi File: Menyimpan Struk
    public void simpanStrukKeFile() {
        String fileName = "struk_" + counter + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("========== STRUK PEMBAYARAN ==========");
            writer.println("ID Pesanan: #" + counter);
            writer.println("Tanggal: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
            writer.println("--------------------------------------");
            
            double subTotal = 0;
            for (MenuItem item : itemPesanan) {
                writer.printf("%-25s Rp%.0f\n", item.getNama(), item.getHarga());
                subTotal += item.getHarga();
            }

            writer.println("--------------------------------------");
            writer.printf("%-25s Rp%.0f\n", "Subtotal", subTotal);

            if (diskonAktif != null) {
                double potongan = subTotal * diskonAktif.getPersentaseDiskon();
                writer.printf("%-25s -Rp%.0f\n", "Diskon (" + diskonAktif.getNama() + ")", potongan);
            }

            double totalBayar = hitungTotal();
            writer.println("======================================");
            writer.printf("%-25s **Rp%.0f**\n", "TOTAL BAYAR", totalBayar);
            writer.println("======================================");
            
            System.out.println(">>> Struk berhasil disimpan ke file: " + fileName);
        } catch (IOException e) {
            System.err.println("!!! Gagal menyimpan struk ke file: " + e.getMessage());
        }
    }
}