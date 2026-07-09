package Tugas;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Objek Anggota
		Anggota anggota = new Anggota();
		
		System.out.print("Masukkan nama anggota: ");
		anggota.setNama(sc.nextLine());
		
		System.out.print("Masukkan ID anggota: ");
		anggota.setIdAnggota(sc.nextLine());
		
		System.out.print("Masukkan email anggota: ");
		anggota.setEmail(sc.nextLine());
		
		
		System.out.println("\nMasukkan data buku yang ingin dipinjam:");
		
		String lanjut;
		do {
			Buku buku = new Buku();
			
			System.out.print("\nMasukkan judul buku: ");
			buku.setJudul(sc.nextLine());
			
			System.out.print("Masukkan penulis buku: ");
			buku.setPenulis(sc.nextLine());
			
			System.out.print("Masukkan ISBN buku: ");
			buku.setIsbn(sc.nextLong());
			sc.nextLine(); // Bersihkan Buffer
			
			anggota.pinjamBuku(buku);
			System.out.println("Buku '" + buku.getJudul() + "' telah dipinjam oleh " + anggota.getNama());

			
			System.out.print("Apakah ingin menambahkan buku lain? (ya/tidak): ");
			lanjut = sc.nextLine();
		} while (lanjut.equalsIgnoreCase("ya"));

		System.out.println("Daftar Buku yang Dipinjam oleh " + anggota.getNama() + ": ");
        anggota.tampilkanBukuPinjaman();

        sc.close();

	}

}
