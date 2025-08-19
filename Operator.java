import java.util.Scanner;

public class Operator {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan Bilangan 1");
        int bill = input.nextInt();
        System.out.println("Masukkan Bilangan 2");
        int bill2 = input.nextInt();


        int jumlah = bill+bill2;
        int kurang = bill+bill2;
        int kali = bill+bill2;
        int bagi = bill+bill2;
        int sisa = bill+bill2;


        System.out.println("Bilangan 1 + BIll");
        System.out.println("Bilangan 2 + bill");
        System.out.println("Hasil Penjumlahan Kedua Bilangan" +jumlah);
        System.out.println("Hasil Penjumlahan Kedua Bilangan" +kurang);
        System.out.println("Hasil Penjumlahan Kedua Bilangan" +kali);
        System.out.println("Hasil Penjumlahan Kedua BIlagan" +bagi);
    



    }
}
