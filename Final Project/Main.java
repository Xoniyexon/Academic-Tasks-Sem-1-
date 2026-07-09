package abacd;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Main {
	private static final String[] namaOlahraga = { "Badminton", "Basket", "Futsal", "Mini Soccer", "Padel" };

	private static final int[] hargaOlahraga = { 50000, 200000, 100000, 150000, 400000 };

	private static final int[] jamBuka = { 8, 8, 8, 8, 8 };
	private static final int[] jamTutup = { 22, 22, 22, 22, 22 };

	private static final int[] lapanganTersedia = { 1, 2 };

	public static void printPilihanOlahraga() {
		System.out.print("\n=== Pilihan Olahraga ===\n");

		for (int i = 0; i < namaOlahraga.length; i++) {
			System.out.printf("%d. %s (Rp. %,d/Jam)%n", (i + 1), namaOlahraga[i], hargaOlahraga[i]);
		}
		System.out.println("6. Batalkan Booking");
		System.out.println("7. Redo Pembatalan Terakhir");
		System.out.println("8. Tampilkan Riwayat Booking");
		System.out.println("Pilih : ");
	}

	public static void printLapangan(String namaOlahraga) {
		System.out.println("\n=== Lapangan " + namaOlahraga + " ===");
		System.out.println("Mau di lapangan mana?");

		for (int i = 0; i < lapanganTersedia.length; i++) {
			System.out.println("Lapangan " + lapanganTersedia[i]);
		}
		System.out.println("Pilih : ");
	}

	public static Sport handleFasilitasBola(Scanner scanner, int hargaDasar, int jamBuka, int jamTutup,
			String namaFasilitas) {
		final int hargaBola = 50000;
		int biayaFasilitas = 0;

		System.out.println(
				"Apakah Anda ingin menambah fasilitas " + namaFasilitas + " (Rp. " + hargaBola + "/Jam)? (Ya/Tidak)");
		System.out.print("Pilih: ");
		String tambahFasilitas = scanner.nextLine();

		if (tambahFasilitas.equalsIgnoreCase("Ya")) {
			biayaFasilitas = hargaBola;
			System.out.println("Fasilitas " + namaFasilitas + " ditambahkan.");
		} else {
			biayaFasilitas = 0;
			System.out.println("Tanpa fasilitas " + namaFasilitas + ".");
		}
		return new CourtWithFacility(hargaDasar, jamBuka, jamTutup, biayaFasilitas);
	}

	public static Sport handleFasilitasKok(Scanner scanner, int hargaDasar, int jamBuka, int jamTutup,
			String namaFasilitas) {
		final int hargaKok = 100000;
		int biayaFasilitas = 0;

		System.out.println(
				"Apakah Anda ingin menambah fasilitas " + namaFasilitas + " (Rp. " + hargaKok + "/Jam)? (Ya/Tidak)");
		System.out.print("Pilih: ");
		String tambahFasilitas = scanner.nextLine();

		if (tambahFasilitas.equalsIgnoreCase("Ya")) {
			biayaFasilitas = hargaKok;
			System.out.println("Fasilitas " + namaFasilitas + " ditambahkan.");
		} else {
			biayaFasilitas = 0;
			System.out.println("Tanpa fasilitas " + namaFasilitas + ".");
		}
		return new CourtWithFacility(hargaDasar, jamBuka, jamTutup, biayaFasilitas);
	}

	public static void printListGym() {
		System.out.println("\n=== Pilihan Gym ===");
		System.out.println("1. Gym SMS");
		System.out.println("2. Gym QBig");
		System.out.println("3. Gym Alsut");
		System.out.println("Pilih : ");
	}

	public static List<Gym> memberList = new ArrayList<>();

	public static void main(String[] args) {

		BookFeature prosesBooking = new BookFeature();
		Scanner scanner = new Scanner(System.in);
		Random rand = new Random();

		int menuUtama;

		Gym member1 = new Gym("Laptop", 1, ((int) (Math.random() * 30)));
		Gym member2 = new Gym("Layar", 2, ((int) (Math.random() * 30)));
		Gym member3 = new Gym("Mouse", 3, ((int) (Math.random() * 30)));
		Gym member4 = new Gym("Keyboard", 4, ((int) (Math.random() * 30)));
		Gym member5 = new Gym("Botol", 5, ((int) (Math.random() * 30)));

		memberList.add(member1);
		memberList.add(member2);
		memberList.add(member3);
		memberList.add(member4);
		memberList.add(member5);

		GymManager gymSMS = new GymManager("Gym SMS", memberList, scanner);
		GymManager gymQBig = new GymManager("Gym QBig", memberList, scanner);
		GymManager gymAlsut = new GymManager("Gym Alsut", memberList, scanner);

		do {
			System.out.println("=== CoreFit Application System ===");
			System.out.println("1. Lihat & Booking Lapangan");
			System.out.println("2. Gym");
			System.out.println("0. Keluar");
			System.out.print("Pilih: ");
			menuUtama = scanner.nextInt();
			scanner.nextLine();

			switch (menuUtama) {
			case 1:
				printPilihanOlahraga();
				int menuPilihanOlahraga = scanner.nextInt();
				scanner.nextLine();

				Sport sportYangDipilih = null;
				String namaOlahraga = "";
				int nomorLapangan = 0;

				switch (menuPilihanOlahraga) {
				case 1:
				case 2:
				case 3:
				case 4:
				case 5:
				    int index = menuPilihanOlahraga - 1;
				    namaOlahraga = Main.namaOlahraga[index];
				    
				    printLapangan(namaOlahraga);
				    nomorLapangan = scanner.nextInt();
				    scanner.nextLine();

				    if (nomorLapangan == 1 || nomorLapangan == 2) {
				        int hargaDasar = hargaOlahraga[index];
				        int jamBukaLapangan = jamBuka[index];
				        int jamTutupLapangan = jamTutup[index];
				        
				        if (menuPilihanOlahraga == 1 || menuPilihanOlahraga == 5) {
				            sportYangDipilih = handleFasilitasKok(scanner, hargaDasar, jamBukaLapangan, jamTutupLapangan, "Kok");
				        } else {
				            sportYangDipilih = handleFasilitasBola(scanner, hargaDasar, jamBukaLapangan, jamTutupLapangan, "Bola");
				        }
				    } else {
				        System.out.println("Pilihan Lapangan Salah.");
				    }
				    break;
				case 6:
					prosesBooking.cancelBooking();
					break;
				case 7:
					prosesBooking.redoLastCancellation();
					break;
				case 8 :
					prosesBooking.displayTransactionHistory();
					break;
				default:
					System.out.println("Pilihan Salah.");
					break;
				}

				if (sportYangDipilih != null) {
					prosesBooking.prosesBooking(sportYangDipilih, namaOlahraga, nomorLapangan);
				}
				break;

			case 2:
				printListGym();
				int menuLapanganGym = scanner.nextInt();
				scanner.nextLine();
				if (menuLapanganGym == 1) {
					gymSMS.handleMenu();
					break;
				} else if (menuLapanganGym == 2) {
					gymQBig.handleMenu();
					break;
				} else if (menuLapanganGym == 3) {
					gymAlsut.handleMenu();
					break;
				} else {
					System.out.println("Pilihan Gym salah.");
				}
				break;
			case 0:
				System.out.println("Thank You.");
				break;
			default:
				System.out.println("Pilihan Salah.");
				break;
			}

		} while (menuUtama != 0);

		scanner.close();
	}
}