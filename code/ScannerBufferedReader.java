package TugasPBO_3_Muhammad_Rifa;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;


public class ScannerBufferedReader {
    public static void main(String[] args) throws IOException {
//        Perbedaan Scanner dan BufferedReader
//        Scanner
//       Untuk mem-parsing input berdasarkan token (kata, angka, dll) menggunakan delimiter (default spasi).

//        BufferedReader
//       Untuk membaca teks karakter per karakter atau baris per baris secara efisien.
        
//        Scanner
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("Scanner");
        System.out.print("Masukkan nama: ");
        String namaScanner = sc.nextLine();
        
        System.out.print("Masukkan umur: ");
        int umurScanner = sc.nextInt();
        
        System.out.println("Halo " + namaScanner + ", umurmu " + umurScanner + " tahun.\n");
        
        sc.nextLine(); 

//        BufferedReader
        System.out.println("Buffered Reader");

        System.out.print("Masukkan nama: ");
        String namaBuffer = br.readLine();

        System.out.print("Masukkan umur: ");
        int umurBuffer = Integer.parseInt(br.readLine()); 
        
        System.out.println("Halo " + namaBuffer + ", umurmu " + umurBuffer + " tahun.\n");
        
        
        
    }
}
