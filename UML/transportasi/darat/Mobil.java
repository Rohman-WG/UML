package bupasha.UML.transportasi.darat;

public class Mobil extends Darat {
    public String tipeMobil;
    public String mesin;

    @Override
    public void print() {
        super.print();
        System.out.println("Tipe Mobil: " + tipeMobil);
        System.out.println("Mesin: " + mesin);
    }
}
