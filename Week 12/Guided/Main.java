package Tugas;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String[] Queue = new String[100];
		int front = 0, rear = 0;

		do {
			System.out.println("Menu:");
			System.out.println("1. Tambahkan Antrean");
			System.out.println("2. Layani Pengunjung");
			System.out.println("3. Lihat Antrian");
			System.out.println("4. Keluar");
			System.out.println("Input : ");
			int choice = scan.nextInt();
			scan.nextLine(); // Buang Buffer

			switch (choice) {
			case 1:
				// Cek apakah antrian penuh
				if (rear >= Queue.length) {
					System.out.println("Antrian Penuh!\n");
					break;
				}

				System.out.println("Masukkan nama pelanggan: ");
				String nama = scan.nextLine();
				System.out.println("Antrian ditambahkan\n");
				// Enqueue
				Queue[rear] = nama;
				rear++;
				break;

			case 2:
				// Cek apakah antrian kosong
				if (front == rear) {
					System.out.println("Antrian Kosong! tidak ada pelanggan untuk dilayani.\n");
					break;
				}

				System.out.println("Pengunjung " + Queue[front] + " dilayani\n");
				// Dequeue
				for (int i = front; i < rear - 1; i++) {
					Queue[i] = Queue[i + 1];
				}
				rear--;
				break;

			case 3:
				// Cek apakah antrian kosong
				if (front == rear) {
					System.out.println("Antrian Kosong!\n");
					break;
				}
				System.out.println("List Antrian:");
				printAntrian(front, rear, Queue);
				break;

			case 4:
				System.out.println("Program Keluar.");
				scan.close();
				System.exit(0);
				
				
			default:
				System.out.println("Pilihan tidak valid!\n");
				break;
			}
		} while (true);
	}

	public static void printAntrian(int front, int rear, String[] Queue) {
		for (int i = front; i < rear; i++) {
			System.out.println((i + 1) + ". " + Queue[i]);
		}
		System.out.println();
	}
}
