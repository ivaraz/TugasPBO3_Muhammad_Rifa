package TugasPBO_3_Muhammad_Rifa;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class SelisihWaktu {

    public static void main(String[] args) throws IOException {
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("--- Menghitung Selisih Waktu ---");
        
        System.out.println("Masukkan Waktu Pertama:");
        System.out.print("Jam (JJ): ");
        int j1 = Integer.parseInt(reader.readLine());
        System.out.print("Menit (MM): ");
        int m1 = Integer.parseInt(reader.readLine());
        System.out.print("Detik (DD): ");
        int d1 = Integer.parseInt(reader.readLine());
        
        System.out.println("\nMasukkan Waktu Kedua:");
        System.out.print("Jam (JJ): ");
        int j2 = Integer.parseInt(reader.readLine());
        System.out.print("Menit (MM): ");
        int m2 = Integer.parseInt(reader.readLine());
        System.out.print("Detik (DD): ");
        int d2 = Integer.parseInt(reader.readLine());

        long totalDetik1 = (j1 * 3600) + (m1 * 60) + d1;
        long totalDetik2 = (j2 * 3600) + (m2 * 60) + d2;
        
        long selisihDetik = Math.abs(totalDetik1 - totalDetik2);
        
        long selisihJam = selisihDetik / 3600;
        selisihDetik %= 3600;
        long selisihMenit = selisihDetik / 60;
        selisihDetik %= 60;

        System.out.println("\n--- Hasil Selisih Waktu ---");
        System.out.println("Selisihnya adalah: "+ selisihJam+ " Jam "+ selisihMenit + " Menit " + selisihDetik + " Detik");
        
    }
}