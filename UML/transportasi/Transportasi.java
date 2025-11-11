package bupasha.UML.transportasi;

public class Transportasi {
    public int kecepatan;
    public String namaKendaraan;

    public void print() {
        System.out.println("Nama Kendaraan: " + namaKendaraan);
        System.out.println("Kecepatan: " + kecepatan + " km/jam");
    }
}
