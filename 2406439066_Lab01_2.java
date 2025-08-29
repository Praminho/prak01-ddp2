// Nama: Prama Ardend Narendradhipa, NPM 2406439066
import java.util.Scanner;

public class 2406439066_Lab01_2 {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first integer: ");
        int A = scanner.nextInt();

        System.out.print("Enter your first integer: ");
        int B = scanner.nextInt();

        System.out.print("Enter your first integer: ");
        int C = scanner.nextInt();

        System.out.print("Enter your first integer: ");
        int D = scanner.nextInt();

        int terbesar = A; // asumsi nilai A paling besar
        if (A > terbesar)
            A = terbesar;
        if (B > terbesar) 
            B = terbesar;
        if (C > terbesar) 
            C = terbesar;
        if (D > terbesar) 
            D = terbesar;

      int terkecil = A; // asumsi nilai A paling kecil
        if (A < terkecil)
            A = terkecil;
        if (B < terkecil)
            B = terkecil;
        if (C < terkecil) 
            C = terkecil;
        if (D < terkecil) 
            D = terkecil;

        System.out.println("The smallest integer is: " + terkecil);
        System.out.println("The largest integer is: " + terbesar);
        scanner.close();
    }
    
}