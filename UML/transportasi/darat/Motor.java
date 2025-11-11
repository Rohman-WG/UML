package bupasha.UML.transportasi.darat;

public class Motor extends Darat {
    public String tipeMotor;
    public String sistemTransmisi;

    @Override
    public void print() {
        super.print();
        System.out.println("Tipe Motor: " + tipeMotor);
        System.out.println("Sistem Transmisi: " + sistemTransmisi);
    }
}