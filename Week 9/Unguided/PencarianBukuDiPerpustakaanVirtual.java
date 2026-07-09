package Tugas;

import java.util.Scanner;

public class PencarianBukuDiPerpustakaanVirtual {
	// Ini fungsi buat cari berdasarkan int, karena perbandingannya harus int dengan int
	public static int cariLinearInt(int[] data, int yangDicari) {
		for (int i = 0; i < data.length; i++) {
			if (data[i] == yangDicari) {
				return i;
			}
		}
		return -1;
	}

	// Ini fungsi buat cari berdasarkan string, karena perbandingannya harus str dengan str
	public static int cariLinearString(String[] data, String yangDicari) {
		for (int i = 0; i < data.length; i++) {
			if (data[i].equalsIgnoreCase(yangDicari)) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Perintah Masukkan berapa Buku
		System.out.println("How many books do you want to input?: ");
		int jumlahBuku = sc.nextInt();

		// Hilangin Buffer
		sc.nextLine();
		
		// Bikin array baru buat masing-masing identitas
		String[] judulBuku = new String[jumlahBuku];
		String[] authorBuku = new String[jumlahBuku];
		int[] tahunBuku = new int[jumlahBuku];

		for (int i = 0; i < jumlahBuku; i++) {
			System.out.print("Input book title " + (i + 1) + ": ");
			judulBuku[i] = sc.nextLine();
			System.out.print("Input book author: ");
			authorBuku[i] = sc.nextLine();
			System.out.println("Input book year of publication: ");
			tahunBuku[i] = sc.nextInt();
			sc.nextLine();
		}
		
		// Menampilkan seluruh daftar buku yang telah dimasukkan :
		System.out.println("Book List:");
		for (int i = 0; i < jumlahBuku; i++) {
			System.out.print(
					(i + 1) + ". Title: " + judulBuku[i] + ", Author: " + authorBuku[i] + ", Year: " + tahunBuku[i]);
			System.out.println();
		}

		// Bertanya ke User mau nyari berdasarkan apa:
		System.out.println("Search By (1) Title, (2) Author, (3) Year");
		int pilihanUser = sc.nextInt();
		sc.nextLine();

		// Mencari
		if (pilihanUser == 1) {
			System.out.println("What title do you want to search for?: ");
			String judulYangDicari = sc.nextLine();

			int hasil = cariLinearString(judulBuku, judulYangDicari);

			if (hasil != -1) {
				System.out.print("Book Found !!! ");
				System.out.println("Title: " + judulBuku[hasil] + ", Author: " + authorBuku[hasil] + ", Year: "
						+ tahunBuku[hasil]);
			} else {
				System.out.println("Book not found.");
			}
			

		} else if (pilihanUser == 2) {
			System.out.println("What author do you want to search for?: ");
			String authorYangDicari = sc.nextLine();
			int hasil = cariLinearString(authorBuku, authorYangDicari);

			if (hasil != -1) {
				System.out.print("Book Found !!! ");
				System.out.println("Title: " + judulBuku[hasil] + ", Author: " + authorBuku[hasil] + ", Year: "
						+ tahunBuku[hasil]);
			} else {
				System.out.println("Book not found.");
			}

			
		} else if (pilihanUser == 3) {
			System.out.println("What year do you want to search for?: ");
			int tahunYangDicari = sc.nextInt();
			int hasil = cariLinearInt(tahunBuku, tahunYangDicari);

			if (hasil != -1) {
				System.out.print("Book Found !!! ");
				System.out.println("Title: " + judulBuku[hasil] + ", Author: " + authorBuku[hasil] + ", Year: "
						+ tahunBuku[hasil]);
			} else {
				System.out.println("Book not found.");
			}
			
		} else {
			System.out.println("Invalid Choice, Please Restart the Program.");
		}

		sc.close();
	}

}
