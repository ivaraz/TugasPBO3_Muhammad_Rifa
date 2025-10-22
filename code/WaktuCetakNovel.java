package TugasPBO_3_Muhammad_Rifa;
import java.io.*;

public class WaktuCetakNovel {

    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("--- Menghitung Waktu Cetak Novel ---");
        
        System.out.print("Masukkan banyaknya novel yang akan dicetak: ");
        int jumlahNovel = Integer.parseInt(br.readLine());
        
        System.out.print("Masukkan tebalnya lembar per novel: ");
        int lembarPerNovel = Integer.parseInt(br.readLine());
        
        long totalLembar = (long) jumlahNovel * lembarPerNovel;
        long totalDetik = totalLembar;
        
        final int DETIK_PER_HARI = 86400;
        final int DETIK_PER_JAM = 3600;
        final int DETIK_PER_MENIT = 60;
        
        long hari = totalDetik / DETIK_PER_HARI;
        long sisaDetik = totalDetik % DETIK_PER_HARI;
        
        long jam = sisaDetik / DETIK_PER_JAM;
        sisaDetik %= DETIK_PER_JAM;
        
        long menit = sisaDetik / DETIK_PER_MENIT;
        sisaDetik %= DETIK_PER_MENIT;
        
        long detik = sisaDetik;
        
        System.out.println("\n--- Waktu yang Diperlukan ---");
        System.out.println("Total Lembar: " + totalLembar);
        System.out.println("Total Detik: " + totalDetik);
        System.out.println("Waktu Selesai: " + 
                           hari + " hari, " + 
                           jam + " jam, " + 
                           menit + " menit, dan " + 
                           detik + " detik.");
                           
    }
}