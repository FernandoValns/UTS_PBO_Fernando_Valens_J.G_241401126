package Jawaban_1;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        //pembuatan sehingga akan terus berjalan kecuali dihentikan langsung dan juga penghitung  sudah berapa banyak aksi dari user
        boolean status = true;
        int penghitungaksi = 0;

        while (status) {
            penghitungaksi++;
            System.out.println("\n Sistem Manajemen Karyawan");
            System.out.println("perulangan aksi dilakukan : " + penghitungaksi + " kali");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Keluar");
            System.out.print("Masukkan pilihan (1-6): ");

            //jika user megunakan akan seperti abc makan akan kembali ke pilihan dan dihitung sebagai aksi
            while (!scanner.hasNextInt()) {
                System.out.println(" Input harus berupa angka (1-6)!");
                scanner.next();
                System.out.print("Masukkan pilihan: ");
            }
            int pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    try {
                        System.out.print("Masukkan ID : ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Masukkan Nama: ");
                        String nama = scanner.nextLine();
                        System.out.print("Masukkan Posisi: ");
                        String posisi = scanner.nextLine();
                        System.out.print("Masukkan Gaji: ");
                        double gaji = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Masukkan Tanggal Masuk (dd-mm-yyyy): ");
                        Date tgl = sdf.parse(scanner.nextLine());
                        perusahaan.tambahKaryawan(new Karyawan(id, nama, posisi, gaji, tgl));
                    } catch (Exception e) {
                        System.out.println("Format tanggal salah!");
                    }
                    break;

                case 2:
                    System.out.print("Masukkan ID yang dihapus: ");
                    perusahaan.hapusKaryawan(scanner.nextInt());
                    break;

                case 3:
                    System.out.print("Masukkan ID: ");
                    int idPos = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Masukkan Posisi Baru: ");
                    perusahaan.ubahPosisi(idPos, scanner.nextLine());
                    break;

                case 4:
                    System.out.print("Masukkan ID: ");
                    int idGaji = scanner.nextInt();
                    System.out.print("Masukkan Gaji Baru: ");
                    perusahaan.ubahgaji(idGaji, scanner.nextDouble());
                    break;

                case 5:
                    perusahaan.Tampilkan();
                    break;

                case 6:
                    status = false;
                    System.out.println("Terima kasih! Total loop: " + penghitungaksi);
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();

    }
}
