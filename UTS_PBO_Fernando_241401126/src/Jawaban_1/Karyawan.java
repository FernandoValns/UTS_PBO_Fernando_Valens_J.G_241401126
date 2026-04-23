package Jawaban_1;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Karyawan {
    protected int ID;
    protected String Nama,Posisi;
    protected double Gaji;
    protected Date Tanggalmasuk;

    public Karyawan(int ID, String Nama, String Posisi,Double Gaji,Date Tanggalmasuk){
        this.ID = ID;
        this.Nama = Nama;
        this.Posisi = Posisi;
        this.Gaji = Gaji;
        this.Tanggalmasuk = Tanggalmasuk;

    }

    public void TampilkanKaryawan(){
        SimpleDateFormat formattanggal = new SimpleDateFormat("dd-MM-yyyy");
        String Tanggalmasuk2 = formattanggal.format(this.Tanggalmasuk);
        System.out.println("ID :" + this.ID);
        System.out.println("Nama :" + this.Nama);
        System.out.println("Posisi :" + this.Posisi);
        System.out.println("Gaji : Rp" + this.Gaji);
        //memnggunakan Simple date format dikarenakan terlalu tidak rapi jika tidak menggunakan itu
        //tanggal akan mejadi seperti thu apri 23 22:42:07 wib dengan ini data akan seperti dd-MM-yyyy
        System.out.println("Tanggal terdaftar menjadi karyawan :" + Tanggalmasuk2);

    }


}