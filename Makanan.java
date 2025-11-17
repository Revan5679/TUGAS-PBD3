public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.printf("  [M] %-20s (Jenis: %-10s) | Harga: Rp%.0f\n", 
                          getNama(), jenisMakanan, getHarga());
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "," + jenisMakanan;
    }
}