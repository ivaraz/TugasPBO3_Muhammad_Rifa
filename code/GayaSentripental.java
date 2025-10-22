package TugasPBO_3_Muhammad_Rifa;

import java.util.Scanner;

public class GayaSentripental {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.println("--- Program Menghitung Gaya Sentripetal ($F_c = mv^2 / r$) ---");

        System.out.print("Masukkan massa benda (m) dalam kg: ");
        double m = input.nextDouble();

        System.out.print("Masukkan kecepatan (v) dalam m/s: ");
        double v = input.nextDouble();

        System.out.print("Masukkan jari-jari lintasan (r) dalam m: ");
        double r = input.nextDouble();


        double gayaSentripetal = (m * Math.pow(v, 2)) / r;

        System.out.println("----------------------------------------------");
        System.out.println("Gaya sentripetal yang dialami benda adalah: " + gayaSentripetal + " N (Newton)");

    }
}