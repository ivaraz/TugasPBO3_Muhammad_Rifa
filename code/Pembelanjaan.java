import java.io.*;
import java.util.Scanner;

public class Pembelanjaan {

    public static void main(String[] args) throws Exception{
        
        String namaFile = "belanja.dat";
        Scanner sc = new Scanner(System.in);

            FileOutputStream fos = new FileOutputStream(namaFile);
            DataOutputStream dos = new DataOutputStream(fos);

            System.out.print("Nama            : ");
            String nama = sc.nextLine();
            
            System.out.print("Total Belanja   : ");
            double totalBelanja = sc.nextDouble();
            
            System.out.print("Diskon (%)      : ");
            double diskon = sc.nextDouble();
            
            System.out.print("Bayar           : ");
            double bayar = sc.nextDouble();

            dos.writeUTF(nama);      
            dos.writeDouble(totalBelanja);
            dos.writeDouble(diskon);
            dos.writeDouble(bayar);
            
            dos.close(); 

            
            FileInputStream fis = new FileInputStream(namaFile);
            DataInputStream dis = new DataInputStream(fis);

            String namaBaca = dis.readUTF();
            double totalBelanjaBaca = dis.readDouble();
            double diskonBaca = dis.readDouble();
            double bayarBaca = dis.readDouble();
            
            dis.close(); 

            double jumlahDiskon = (diskonBaca / 100) * totalBelanjaBaca;
            double totalAkhir = totalBelanjaBaca - jumlahDiskon;
            double kembalian = bayarBaca - totalAkhir;

            System.out.println("\n--- Struk Belanja ---");
            System.out.println("Nama            : " + namaBaca);
            System.out.println("Total Belanja   : " + totalBelanjaBaca);
            System.out.println("Diskon (%)      : " + diskonBaca);
            System.out.println("Total           : " + totalAkhir);
            System.out.println("Bayar           : " + bayarBaca);
            System.out.println("Kembalian       : " + kembalian);

        
    }
}