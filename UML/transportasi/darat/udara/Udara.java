package bupasha.UML.transportasi.darat.udara;

import bupasha.UML.transportasi.Transportasi;

public class Udara extends Transportasi {
    public int ketinggianMaks;
    public String jenisMesin;

    @Override
    public void print() {
        super.print();
        System.out.println("Ketinggian Maksimum: " + ketinggianMaks + " meter");
        System.out.println("Jenis Mesin: " + jenisMesin);
    }
}