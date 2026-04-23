package Jawaban_3;

import java.util.Random;

public class LotreBoard {
    protected char[][] Board;
    protected boolean[][] Revealed;
    protected int[][] Data;
    //membuat board yang akan dipakai
    public void generateBoard(){
        for(int baris = 0; baris < 4; baris++){
            for(int kolom = 0; kolom < 5; kolom++){
                Board[baris][kolom] = '*';
                Revealed[baris][kolom] = false;
                Data[baris][kolom] = 0;
            }
        }
        //pemberian bom dengan random
        Random random = new Random();
        int bombs = 0;
        while (bombs < 2) {
            int baris = random.nextInt(4);
            int kolom = random.nextInt(5);
            if (Data[baris][kolom] == 0){
                Data[baris][kolom] = 1;
                bombs++;
            }
        }
    }
    public LotreBoard(){
        Board = new char[4][5];
        Revealed = new boolean[4][5];
        Data = new int[4][5];
        generateBoard();
    }

    void displayBoard(){
        for(int baris = 0; baris < 4; baris++){
            for(int kolom = 0; kolom < 5; kolom++){
                System.out.print(Board[baris][kolom] + " ");
            }
            System.out.println();
        }
    }
    //validasi jika user memilih kotak yang sama
    public boolean guess(int baris, int kolom){
        if(Revealed[baris][kolom]){
            System.out.println("kota sudah dibuka tidak bisa dibuka lagi");
            return true;
        }
        Revealed[baris][kolom] = true;

        if(Data[baris][kolom] == 1){
            Board[baris][kolom] = 'X';
            return false;
        }else{
            Board[baris][kolom] = 'O';
            System.out.println("Kotak aman");
            return true;
        }
    }
    //peberian hitungan dikarenakan kita sudah tahu akan ada 18 benar jika user bertemu dengan bom sebelum 18 benar maka kalah
    public boolean isGameOver(){
        int hitungAman = 0;
        for (int baris = 0; baris < 4; baris++) {
            for (int kolom = 0; kolom < 5; kolom++) {
                if (Revealed[baris][kolom] && Data[baris][kolom] == 1) return true;
                if (Revealed[baris][kolom] && Data[baris][kolom] == 0) hitungAman++;
            }
        }
        return hitungAman == 18;
    }
    public boolean isWin() {
        int hitungAman = 0;
        for (int baris = 0; baris < 4; baris++) {
            for (int kolom = 0; kolom < 5; kolom++) {
                if (Revealed[baris][kolom] && Data[baris][kolom] == 0) hitungAman++;
            }
        }
        return hitungAman == 18;
    }
}
