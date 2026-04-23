package Jawaban_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotre = new LotreBoard();

        System.out.println("selamat datang ke Lottery Gosok");
        lotre.displayBoard();

        //pemberian perulangan sampai ketemu dengan bomb
        while (true) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");
            int baris = scanner.nextInt();
            int kolom = scanner.nextInt();

            //jika user melebihi batas akan divalidasi sehingga user dapat memilih lagi
            if (baris < 0 || baris > 3 || kolom < 0 || kolom > 4) {
                System.out.println("maaf kordinas tidak bisa dikarenakan batas.Gunakan baris 0-3 dan kolom 0-4.");
                continue;
            }

            boolean hasil = lotre.guess(baris, kolom);

            //jika bertemu dengan bomb maka game akan berakhir dan memberikan hasil akhir
            if (!hasil) {
                System.out.println("Anda menemukan bom sehingga Permainan berakhir.");
                lotre.displayBoard();
                break;
            }

            if (lotre.isGameOver()) {
                if (lotre.isWin()) {
                    System.out.println("Selamat anda menang");
                }
                lotre.displayBoard();
                break;
            }
            lotre.displayBoard();
        }
        scanner.close();
    }
}