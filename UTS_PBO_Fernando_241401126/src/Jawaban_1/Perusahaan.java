package Jawaban_1;

import java.util.ArrayList;

public class Perusahaan{
    //menggunakan di list dikarenakan di soal tidak ditentukan batas
    protected ArrayList<Karyawan> Daftar_karyawan;

    public Perusahaan(){
        this.Daftar_karyawan = new ArrayList<>();
    }
    //dalam penambahan ada pengecek langsung untuk duplikat dan gaji bila negatif tidak bisa
    public void tambahKaryawan(Karyawan karyawan){
        //pengecek duplikat
        for (Karyawan dalamList : Daftar_karyawan) {
            if (dalamList.ID == karyawan.ID) {
                System.out.println("ID karyawan sudah terpakai sehingga gagal");
                return;
            }
        }
        //pengecek gaji
        if (karyawan.Gaji < 0){
            System.out.println("maaf gaji tidak bisa negatif");
        }
        Daftar_karyawan.add(karyawan);
        System.out.println("Karyawan telah ditambahkan ");
    }
    //dalam penghapusan karyawan terdapat pengecekan jika id karyawan ada atau tidak
    public void hapusKaryawan(int ID_yangdicari){
        for (int karyawan_yangdicari = 0; karyawan_yangdicari < Daftar_karyawan.size(); karyawan_yangdicari++){
            if(Daftar_karyawan.get(karyawan_yangdicari).ID == ID_yangdicari){
                Daftar_karyawan.remove(karyawan_yangdicari);
                System.out.println("karyawan dihapus");
                return;
            }
        }
        System.out.println("ID" + ID_yangdicari + "tidak ditemukan");
    }
    //public ubah posisi dan gaji hampir sama dikarenakan keduanya berhimpun ke ID karyawan
    public void ubahPosisi(int ID_yangdicari,String posisibaru){
        for (Karyawan karyawan : Daftar_karyawan){
            if(karyawan.ID == ID_yangdicari){
                karyawan.Posisi = posisibaru;
                System.out.println("posisi karyawan telah diubah");
                return;
            }
        }
        System.out.println("ID tidak ditemukan");
    }
    public void ubahgaji(int ID_yangdicari, double Gajibaru){
        if(Gajibaru < 0) {
            System.out.println("gaji tidak boleh negatif");
            return;
        }
        for (Karyawan karyawan : Daftar_karyawan){
            if(karyawan.ID == ID_yangdicari){
                karyawan.Gaji = Gajibaru;
                System.out.println("Gaji telah diperbarui");
                return;
            }
        }
        System.out.println("Id tidak ditemukan");
    }
    //penampilan dari hasil karyawan jika dafta kosong tidak akan mengerluarkan daftar dan memberikan hasil dari isempty
    public void Tampilkan(){
        if(Daftar_karyawan.isEmpty()){
            System.out.println("daftar karyawan kosong");
        }else{
            System.out.println("Daftar Karyawan Perusahaan");
            for (Karyawan karyawan : Daftar_karyawan){
                karyawan.TampilkanKaryawan();
            }
        }
    }
}
