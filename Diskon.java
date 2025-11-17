public class Diskon extends MenuItem {
    private double persentaseDiskon; 

    // Diskon memiliki harga dasar 0
    public Diskon(String nama, double persentaseDiskon) {
        super(nama, 0.0, "Diskon"); 
        this.persentaseDiskon = persentaseDiskon;
    }

    public double getPersentaseDiskon() {
        return persentaseDiskon;
    }

    @Override
    public void tampilMenu() {
        System.out.printf("  [D] %-20s (Diskon %.0f%%)\n", 
                          getNama(), persentaseDiskon * 100);
    }
    
    @Override
    public String toFileString() {
        return super.toFileString() + "," + persentaseDiskon;
    }
}