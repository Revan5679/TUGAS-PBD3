import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;
    private static final String FILE_NAME = "menu_data.txt"; // Nama File

    public Menu() {
        this.daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }
    
    // Metode baru untuk menghapus item
    public boolean hapusItem(String nama) {
        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            if (item.getNama().equalsIgnoreCase(nama)) {
                daftarMenu.remove(i);
                return true; 
            }
        }
        return false; 
    }

    public MenuItem cariItem(String nama) throws MenuNotFoundException {
        for (MenuItem item : daftarMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new MenuNotFoundException("Item menu '" + nama + "' tidak ditemukan.");
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n===== DAFTAR MENU RESTORAN =====");
        boolean menuKosong = true;
        
        for (MenuItem item : daftarMenu) {
            item.tampilMenu(); 
            menuKosong = false;
        }

        if (menuKosong) {
            System.out.println("Menu belum tersedia. Silakan tambahkan item baru.");
        }
        System.out.println("================================\n");
    }

    // Operasi File: Menyimpan Menu
    public void simpanMenuKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (MenuItem item : daftarMenu) {
                writer.println(item.toFileString());
            }
            System.out.println(">>> Daftar menu berhasil disimpan ke " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("!!! Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // Operasi File: Memuat Menu
    public void muatMenuDariFile() {
        daftarMenu.clear(); 
        try (Scanner fileScanner = new Scanner(new File(FILE_NAME))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                
                if (parts.length < 4) continue; 
                
                String nama = parts[0];
                double harga = Double.parseDouble(parts[1]);
                String kategori = parts[2];
                
                if (kategori.equalsIgnoreCase("Makanan")) {
                    String jenisMakanan = parts[3];
                    daftarMenu.add(new Makanan(nama, harga, jenisMakanan));
                } else if (kategori.equalsIgnoreCase("Minuman")) {
                    String jenisMinuman = parts[3];
                    daftarMenu.add(new Minuman(nama, harga, jenisMinuman));
                } else if (kategori.equalsIgnoreCase("Diskon")) {
                    double persentaseDiskon = Double.parseDouble(parts[3]);
                    // Harga di Diskon harus 0, tapi kita gunakan konstruktor diskon
                    daftarMenu.add(new Diskon(nama, persentaseDiskon));
                }
            }
            System.out.println(">>> Daftar menu berhasil dimuat dari " + FILE_NAME + ".");
        } catch (FileNotFoundException e) {
            System.err.println("!!! File menu " + FILE_NAME + " tidak ditemukan. Menu kosong.");
        } catch (Exception e) {
             System.err.println("!!! Error saat memuat data menu: " + e.getMessage());
        }
    }
}

class MenuNotFoundException extends Exception {
    public MenuNotFoundException(String message) {
        super(message);
    }
}