import java.io.*;

public class HitungBuah {

    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("--- Menghitung Total Buah ---");
        
        System.out.print("Masukkan jumlah buah mangga yang dibeli: ");
        int manggaBeli = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan jumlah tetangga: ");
        int tetangga = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan jumlah jambu per tetangga: ");
        int jambuPerTetangga = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan jumlah mangga yang busuk: ");
        int manggaBusuk = Integer.parseInt(br.readLine());
        
        int totalJambu = tetangga * jambuPerTetangga;
        int manggaAkhir = manggaBeli - manggaBusuk;
        int totalBuah = manggaAkhir + totalJambu;
        
        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("Total jambu yang dibeli: " + totalJambu + " pcs");
        System.out.println("Total mangga (setelah dikembalikan): " + manggaAkhir + " pcs");
        System.out.println("Total buah yang dimiliki: " + totalBuah + " pcs");
        
    }
}