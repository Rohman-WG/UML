package bupasha.UML.transportasi.darat;

import bupasha.UML.transportasi.Transportasi;

public class Darat extends Transportasi {
    public int banyakRoda;
    public String bahanBakar;
    public String merek;

    @Override
    public void print() {
        super.print();
        System.out.println("Banyak Roda: " + banyakRoda);
        System.out.println("Bahan Bakar: " + bahanBakar);
        System.out.println("Merek: " + merek);
    }
}
