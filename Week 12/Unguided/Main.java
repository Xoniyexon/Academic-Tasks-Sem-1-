package Tugas;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		QueueOrder antrian = new QueueOrder(100);
		StackOrder history = new StackOrder(100);

		int pilihan;

		System.out.println("================================================");
		System.out.printf("%30s", "Padang Resto\n");
		System.out.printf("%44s", "Jl. Kenangan Terindah No. 13, Tangerang\n");
		System.out.println("================================================");
		
		do {
			System.out.println("1. Tambah Pesanan");
			System.out.println("2. Lihat Antrian Pesanan");
			System.out.println("3. Selesaikan Pesanan");
			System.out.println("4. Lihat History Pesanan Selesai");
			System.out.println("5. Keluar");
			System.out.print("Pilihan: ");
			pilihan = scanner.nextInt();
			scanner.nextLine(); // Hapus Buffer

			switch (pilihan) {
			case 1:
				System.out.println("Masukkan Detail Pesanan: ");
				System.out.print("Nama Pelanggan: ");
				String nama = scanner.nextLine();

				System.out.print("Nomor Meja: ");
				int meja = scanner.nextInt();
				scanner.nextLine(); // Hapus Buffer

				System.out.print("Pesanan: ");
				String pesanan = scanner.nextLine();

				System.out.print("Jumlah Pesanan: ");
				int jumlah = scanner.nextInt();
				scanner.nextLine(); // Hapus Buffer

				Order order = new Order(nama, meja, pesanan, jumlah);
				antrian.enqueue(order);
				break;

			case 2:
				antrian.display();
				break;

			case 3:
				Order selesai = antrian.dequeue();

				if (selesai != null) {
					history.push(selesai);
				}
				break;

			case 4:
				history.display();
				break;

			case 5:
				System.out.println("Terimakasih sudah menggunakan sistem ini!");
				System.out.println("Keluar dari sistem.");
				break;

			default:
				System.out.println("Pilihan tidak valid! Silahkan pilih 1-5.");
				break;
			}

		} while (pilihan != 5);

		scanner.close();
	}
}