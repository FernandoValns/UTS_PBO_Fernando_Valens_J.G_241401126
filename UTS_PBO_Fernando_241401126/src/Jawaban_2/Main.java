package Jawaban_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double totalBiaya = 0;
        int totalKendaraan = 0;
        String lanjut = "y";

        System.out.println(" Welcome to ParkingChan");

        while (lanjut.equalsIgnoreCase("y")) {
            //pemasukan data terhadap kendaraannya
            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
            String jenis = input.nextLine();

            Kendaraan kendaraan= new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String tipeInput = input.nextLine();

            //manual dengan langsung dari hitungan
            if (tipeInput.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int jam = input.nextInt();
                input.nextLine();
                kendaraan.hitungBiaya(jam);
            } else {
                //type time dengan waktu masuk dan waktur keluar
                System.out.print("Enter entry time  : ");
                int masuk = input.nextInt();
                System.out.print("Enter exit time   : ");
                int keluar = input.nextInt();
                input.nextLine();
                kendaraan.hitungBiaya(masuk, keluar);
            }
            //penampilan dari hasil akan tetapi bukan hasil akhir
            kendaraan.tampilkan();

            totalBiaya += kendaraan.getBiaya();
            totalKendaraan++;
            //perulangan
            System.out.print("\nAdd another vehicle? (y/n): ");
            lanjut = input.nextLine();
        }

        //penampilan akhir setelah diakumulasi dari beberapa kendaraan
        System.out.println("\nSummary");
        System.out.println("Total Vehicle Final      : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : Rp" + totalBiaya);
        System.out.println("Thank You");
        input.close();
    }
}