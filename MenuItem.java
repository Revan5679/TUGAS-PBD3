public abstract class MenuItem {
    private String nama;
    private double harga;
    private String kategori;

    // Konstruktor
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }
    
    // Setter 
    public void setHarga(double harga) { this.harga = harga; }

    // Metode abstrak 
    public abstract void tampilMenu();

    // Metode untuk penyimpanan file
    public String toFileString() {
        return nama + "," + harga + "," + kategori;
    }
}