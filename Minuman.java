public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.printf("  [N] %-20s (Jenis: %-10s) | Harga: Rp%.0f\n", 
                          getNama(), jenisMinuman, getHarga());
    }

    @Override
    public String toFileString() {
        // Tambahkan jenisMinuman di akhir
        return super.toFileString() + "," + jenisMinuman;
    }
}