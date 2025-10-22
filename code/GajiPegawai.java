package TugasPBO_3_Muhammad_Rifa;
import java.util.Scanner;

public class GajiPegawai {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String NIK, Nama_Karyawan, Alamat, Jabatan;
        double Gaji_Pokok, Tunjangan_Jabatan,Tunjangan_Istri, Tunjangan_Anak,Total_Gaji, Pajak_Penghasilan, Gaji_Bersih;
        
        System.out.print("Nomor Induk Karyawan : ");
        NIK = sc.nextLine();
        
        System.out.print("Nama Karyawan : ");
        Nama_Karyawan = sc.nextLine();
        
        System.out.print("Alamat : ");
        Alamat = sc.nextLine();
        
        System.out.print("Jabatan : ");
        Jabatan = sc.next();
        
        System.out.print("Gaji Pokok : ");
        Gaji_Pokok = sc.nextDouble();
        
        System.out.print("Tunjangan Jabatan : ");
        Tunjangan_Jabatan = sc.nextDouble();
        
        System.out.print("Tunjangan Istri : ");
        Tunjangan_Istri = sc.nextDouble();
        
        System.out.print("Tunjangan Anak : " );
        Tunjangan_Anak = sc.nextDouble();
        
        Total_Gaji = Gaji_Pokok + Tunjangan_Jabatan + Tunjangan_Anak + Tunjangan_Istri;
        System.out.println("Total Gaji : " + Total_Gaji);
        
        Pajak_Penghasilan = 0.1 * (Gaji_Pokok + Tunjangan_Jabatan + Tunjangan_Anak);
        System.out.println("Pajak Penghasilan : " + Pajak_Penghasilan);
        
        Gaji_Bersih = Total_Gaji - Pajak_Penghasilan;
        System.out.println("Gaji Bersih : " + Gaji_Bersih);
        
    }
    
}
