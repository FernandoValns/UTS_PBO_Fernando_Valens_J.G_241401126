package Jawaban_2;

public class Kendaraan {
    protected String jnsKendaraan;
    protected int durasiparkir;
    protected double Biaya;

    public Kendaraan(String jnsKendaraan) {
        this.jnsKendaraan = jnsKendaraan;
    }
    //tipe manual
    public void hitungBiaya(int jam) {
        this.durasiparkir = jam;
        prosesBiaya();
    }
    //tipe waktu/time
    public void hitungBiaya(int masuk, int keluar) {
        this.durasiparkir = keluar - masuk;
        if (this.durasiparkir <= 0) this.durasiparkir = 1;
        prosesBiaya();
    }

    //pemberian harga per waktu jam
    private void prosesBiaya() {
        double tarifPerJam;
        if (jnsKendaraan.equalsIgnoreCase("motor")) {
            tarifPerJam = 2000;
        } else if (jnsKendaraan.equalsIgnoreCase("mobil")) {
            tarifPerJam = 5000;
        } else { // Truk
            tarifPerJam = 10000;
        }

        this.Biaya = this.durasiparkir * tarifPerJam;

        if (this.durasiparkir > 5) {
            this.Biaya *= 0.9;
        }
    }
    //penambilan hasil mirip dengan contoh
    public void tampilkan() {
        System.out.println("Ringkasan dari parkir");
        System.out.println("Vehicle Type : " + this.jnsKendaraan);
        System.out.println("Parking Time : " + this.durasiparkir + " hour(s)");
        System.out.println("Total Fee    : Rp" + this.Biaya);
    }
    //getter untuk biaya
    public double getBiaya() {
        return this.Biaya;
    }
}

