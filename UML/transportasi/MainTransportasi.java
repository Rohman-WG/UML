package bupasha.UML.transportasi;
import bupasha.UML.transportasi.darat.Mobil;
import bupasha.UML.transportasi.darat.Motor;
import bupasha.UML.transportasi.darat.udara.Udara;

public class MainTransportasi {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.namaKendaraan = "Toyota Avanza";
        mobil.kecepatan = 180;
        mobil.banyakRoda = 4;
        mobil.bahanBakar = "Bensin";
        mobil.merek = "Toyota";
        mobil.tipeMobil = "MPV";
        mobil.mesin = "1.5L Dual VVT-i";
        mobil.print();

        System.out.println();

        Motor motor = new Motor();
        motor.namaKendaraan = "Yamaha NMAX";
        motor.kecepatan = 120;
        motor.banyakRoda = 2;
        motor.bahanBakar = "Bensin";
        motor.merek = "Yamaha";
        motor.tipeMotor = "Skuter";
        motor.sistemTransmisi = "CVT";
        motor.print();

        System.out.println();

        Udara pesawat = new Udara();
        pesawat.namaKendaraan = "Boeing 737";
        pesawat.kecepatan = 850;
        pesawat.ketinggianMaks = 12000;
        pesawat.jenisMesin = "Turbofan";
        pesawat.print();
        
    }
}