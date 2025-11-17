import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class RestoranApp {

    // Helper method untuk memuat/menampilkan struk lama (I/O File)
    private static void muatStruk(Scanner scanner) {
        System.out.print("Masukkan ID Struk (misal: 1): ");
        try {
            int idStruk = scanner.nextInt();
            scanner.nextLine();
            String fileName = "struk_" + idStruk + ".txt";
            
            File file = new File(fileName);
            if (!file.exists()) {
                System.out.println("!!! Struk dengan ID " + idStruk + " tidak ditemukan.");
                return;
            }

            System.out.println("\n========== ISI STRUK #" + idStruk + " ==========");
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }
            fileReader.close();
            System.out.println("==============================================");

        } catch (InputMismatchException e) {
            System.err.println("!!! Input tidak valid. Harap masukkan angka.");
            scanner.nextLine();
        } catch (FileNotFoundException e) {
            System.err.println("!!! Struk tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        
        menuRestoran.muatMenuDariFile();

        boolean running = true;
        
        // Struktur Pengulangan: Menu Utama
        while (running) {
            System.out.println("\n=================================");
            System.out.println("  SISTEM MANAJEMEN RESTORAN  ");
            System.out.println("=================================");
            System.out.println("1. Manajemen Menu (Tambah/Hapus)"); // Diubah menjadi submenu
            System.out.println("2. Tampilkan Menu Restoran");
            System.out.println("3. Terima Pesanan Pelanggan");
            System.out.println("4. Muat/Tampilkan Struk Lama");
            System.out.println("5. Keluar Program & Simpan Menu");
            System.out.println("---------------------------------");
            System.out.print("Pilih Opsi (1-5): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine(); 

                // Struktur Keputusan: Memproses Pilihan Menu
                switch (pilihan) {
                    case 1:
                        menuManajemen(scanner, menuRestoran);
                        break;
                    case 2:
                        menuRestoran.tampilkanSemuaMenu();
                        break;
                    case 3:
                        prosesPesanan(scanner, menuRestoran);
                        break;
                    case 4:
                        muatStruk(scanner);
                        break;
                    case 5:
                        menuRestoran.simpanMenuKeFile();
                        running = false;
                        System.out.println("Terima kasih. Program ditutup.");
                        break;
                    default:
                        System.out.println("!!! Pilihan tidak valid. Silakan coba lagi.");
                }
            } catch (InputMismatchException e) {
                System.err.println("!!! Input tidak valid. Harap masukkan angka.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    
    // --- SUBMENU MANAJEMEN MENU BARU ---
    
    // Metode untuk submenu manajemen menu
    private static void menuManajemen(Scanner scanner, Menu menuRestoran) {
        boolean manajemen = true;
        while(manajemen) {
            System.out.println("\n--- SUBMENU MANAJEMEN MENU ---");
            System.out.println("1. Tambah Item Baru");
            System.out.println("2. Hapus Item");
            System.out.println("3. Kembali ke Menu Utama");
            System.out.print("Pilih Opsi (1-3): ");
            
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch(pilihan) {
                    case 1:
                        tambahItemMenu(scanner, menuRestoran); 
                        break;
                    case 2:
                        hapusItemMenu(scanner, menuRestoran); 
                        break;
                    case 3:
                        manajemen = false;
                        break;
                    default:
                        System.out.println("!!! Pilihan tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.err.println("!!! Input tidak valid. Harap masukkan angka.");
                scanner.nextLine();
            }
        }
    }
    
    // Metode untuk menghapus item
    private static void hapusItemMenu(Scanner scanner, Menu menuRestoran) {
        System.out.println("\n--- Hapus Item ---");
        menuRestoran.tampilkanSemuaMenu();
        System.out.print("Masukkan Nama Item yang akan dihapus: ");
        String namaHapus = scanner.nextLine();
        
        if (menuRestoran.hapusItem(namaHapus)) {
            System.out.println(">>> Item '" + namaHapus + "' berhasil dihapus dari menu.");
        } else {
            System.out.println("!!! Item '" + namaHapus + "' tidak ditemukan. Gagal menghapus.");
        }
    }
    
    // --- METODE LAMA YANG DIBUTUHKAN ---
    
    // Metode untuk menambah item baru
    private static void tambahItemMenu(Scanner scanner, Menu menuRestoran) {
        System.out.println("\n--- Tambah Item ---");
        System.out.print("Jenis (Makanan/Minuman/Diskon): ");
        String jenis = scanner.nextLine();
        System.out.print("Nama Item: ");
        String nama = scanner.nextLine();
        
        try {
            if (jenis.equalsIgnoreCase("Makanan") || jenis.equalsIgnoreCase("Minuman")) {
                System.out.print("Harga (contoh: 50000): ");
                double harga = scanner.nextDouble();
                scanner.nextLine(); 
                System.out.print("Detail Jenis (" + jenis + "): ");
                String detail = scanner.nextLine();
                
                if (jenis.equalsIgnoreCase("Makanan")) {
                    menuRestoran.tambahItem(new Makanan(nama, harga, detail));
                } else {
                    menuRestoran.tambahItem(new Minuman(nama, harga, detail));
                }
                System.out.println(">>> " + nama + " berhasil ditambahkan ke menu.");

            } else if (jenis.equalsIgnoreCase("Diskon")) {
                System.out.print("Persentase Diskon (contoh: 0.1 untuk 10%): ");
                double diskon = scanner.nextDouble();
                scanner.nextLine(); 
                menuRestoran.tambahItem(new Diskon(nama, diskon));
                System.out.println(">>> Diskon " + nama + " berhasil ditambahkan.");
            } else {
                System.out.println("!!! Jenis item tidak dikenal.");
            }
        } catch (InputMismatchException e) {
            System.err.println("!!! Input harga/diskon harus berupa angka.");
            scanner.nextLine(); 
        }
    }

    // Metode untuk memproses pesanan
    private static void prosesPesanan(Scanner scanner, Menu menuRestoran) {
        Pesanan pesananBaru = new Pesanan();
        boolean selesai = false;
        
        System.out.println("\n--- MULAI PESANAN BARU ---");
        menuRestoran.tampilkanSemuaMenu();

        // Struktur Pengulangan: Memilih Item
        while (!selesai) {
            System.out.print("Masukkan Nama Item (atau 'BAYAR' untuk selesai): ");
            String namaItem = scanner.nextLine();

            if (namaItem.equalsIgnoreCase("BAYAR")) {
                selesai = true;
                break;
            }

            try {
                // Pengecualian (Exception) saat mencari item
                MenuItem item = menuRestoran.cariItem(namaItem);
                pesananBaru.tambahItem(item);
                System.out.println("   [+] " + item.getNama() + " ditambahkan.");

            } catch (MenuNotFoundException e) {
                System.err.println(e.getMessage());
            } 
        }

        // Hitung dan Tampilkan Struk 
        if (pesananBaru.hitungTotal() > 0 || pesananBaru.getDiskonAktif() != null) {
            pesananBaru.tampilkanStruk();
            pesananBaru.simpanStrukKeFile();
        } else {
             System.out.println("!!! Pesanan dibatalkan karena tidak ada item.");
        }
    }
}