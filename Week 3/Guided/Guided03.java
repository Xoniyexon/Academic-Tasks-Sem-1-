package TugasW3;

import java.util.Scanner;

public class Guided03 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		// Deklarasi dan Inisialisasi Variabel Harga Ice Cream dalam rupiah
		int HargaIceCreamCup = 16000;
		int HargaIceCreamCone = 12000;
		int HargaIceCreamRoti = 10000;
		
		// Input jumlah Ice Cream yang terjual
		System.out.println("Jumlah Ice Cream Cup yang terjual: ");
		int JumlahIceCreamCup = scanner.nextInt();
		
		System.out.println("Jumlah Ice Cream Cone yang terjual: ");
		int JumlahIceCreamCone = scanner.nextInt();
	
		System.out.println("Jumlah Ice Cream Roti yang terjual: ");
		int JumlahIceCreamRoti = scanner.nextInt();
		
		// Menghitung Total Penjualan menggunakan operasi aritmatika
		double TotalPenjualan = (JumlahIceCreamCup * HargaIceCreamCup) + (JumlahIceCreamCone * HargaIceCreamCone) + (JumlahIceCreamRoti * HargaIceCreamRoti);
		
		// Total Penjualan Hari Ini
		System.out.printf("Total Penjualan Hari Ini : Rp.%.0f\n", TotalPenjualan);
		
		scanner.close();
		
		// Total Penjualan ditambah  Pajak 11%
		double TotalPajak = (TotalPenjualan * 0.11);
		System.out.printf("Total Pajak Hari Ini : Rp. %.1f\n", TotalPajak);
		
		// Total Service Fee Hari Ini
		double TotalServiceFee = (TotalPenjualan * 0.05);
		System.out.printf("Total Service Fee Hari Ini : Rp. %.1f\n", TotalServiceFee);
		
		// Total Penjualan Bersih Hari Ini
		double TotalBersih = (TotalPenjualan - TotalPajak - TotalServiceFee);
		System.out.printf("Total Penjualan Bersih Hari Ini : Rp. %.1f\n", TotalBersih);
		
		
		
		
		

		
		
		
		
		
		

	}

}
