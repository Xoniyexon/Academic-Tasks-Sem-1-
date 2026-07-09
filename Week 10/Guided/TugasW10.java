package Tugas;
import java.util.Scanner;

public class TugasW10 {

	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		Mobil mobil1 = new Mobil();
		
		System.out.println("Masukkan Detail Dari Mobil yang ingin di data: ");
		System.out.print("Masukkan warna mobil: ");
		mobil1.setWarna(scanner.nextLine());
		
		System.out.print("Masukkan merk mobil: ");
		mobil1.setMerk(scanner.nextLine());
		
		System.out.println("Masukkan tahun produksi mobilL ");
		mobil1.setTahunProduksi(scanner.nextInt());
		System.out.println();
		System.out.println("Berikut adalah data mobil yang telah diinputkan : ");
		mobil1.tampilkanInfo();
		
		scanner.close();
		
		
	}

}
