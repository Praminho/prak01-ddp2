// Nama: Prama Ardend Narendradhipa, NPM 2406439066
import java.util.Scanner;
import java.util.Random;

public class 2406439066_Lab01_3 {
    public static void main (String[] args) {
       Scanner scanner = new Scanner(System.in);
       Random random = new Random();

       System.out.print("Masukkan kalimat anda: ");
       String sentence = scanner.nextLine();

       // untuk menghitung jumlah kata awal
       int awal = random.nextInt(sentence.length() - 1);

       // untuk menghitung jumlah kata akhir
       int akhir = awal + 1 + random.nextInt(sentence.length() - awal - 1); // +1 agar != awal

        System.out.print("Apa substring dari indeks " + awal + " hingga " + akhir + "? ");
        String jawab = scanner.nextLine();
        String substringBenar = sentence.substring(awal, akhir);

        if (jawab.equals(substringBenar)) {
            System.out.println("Benar! Keren, kamu jago string!");
        } else {
            System.out.println("Salah. Jawaban yang benar: " + substringBenar);
        }

       scanner.close();
   }
}
