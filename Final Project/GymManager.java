package abacd;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GymManager {
	private Scanner scanner;
	private List<Gym> memberList;
	private List<Gym> activeMembers;
	private List<Gym> waitingList;
	private final int maxCapacity = 3;
	private String gymName;

	public GymManager(String gymName, List<Gym> memberList, Scanner scanner) {
		this.gymName = gymName;
		this.memberList = memberList;
		this.activeMembers = new ArrayList<>();
		this.waitingList = new ArrayList<>();
		this.scanner = scanner;
	}

	public void showMenu() {
		System.out.println("\n=== " + gymName + " ===");
		System.out.println("1. Cek Member Kamu");
		System.out.println("2. Daftar Member Baru");
		System.out.println("3. Lihat Orang-Orang yang didalam Gym");
		System.out.println("4. Keluar dari Gym");
		System.out.println("5. Lihat Semua Member Gym");
		System.out.println("6. Lihat Waiting List");
		System.out.println("Pilih : ");
	}

	public void handleMenu() {
		showMenu();
		int pilihan = scanner.nextInt();
		scanner.nextLine();

		switch (pilihan) {
		case 1:
			cekMember();
			break;
		case 2:
			daftarMemberBaru();
			break;
		case 3:
			lihatMemberAktif();
			break;
		case 4:
			keluarDariGym();
			break;
		case 5:
			lihatSemuaMember();
			break;
		case 6:
			lihatWaitingList();
			break;
		default:
			System.out.println("Pilihan Salah.");
			break;
		}
	}

	private void cekMember() {
		System.out.println("Cari berdasarkan apa?");
		System.out.println("1. Nama");
		System.out.println("2. ID");
		System.out.println("Pilih : ");
		int pilihan = scanner.nextInt();
		scanner.nextLine();

		Gym foundMember = null;

		switch (pilihan) {
		case 1:
			foundMember = cariMemberByNama();
			break;
		case 2:
			foundMember = cariMemberByID();
			break;
		default:
			System.out.println("Pilihan Salah.");
			return;
		}

		if (foundMember != null) {
			tampilkanDataMember(foundMember);
			if (foundMember.getSisaHari() > 0) {
				tawarkanMasukGym(foundMember);
			} else {
				System.out.println("Maaf, masa aktif member Anda sudah habis. Silakan daftar ulang.");
			}
		}
	}

	private Gym cariMemberByNama() {
		System.out.println("Masukkan Nama Member yang dicari:");
		String namaCari = scanner.nextLine();

		for (int i = 0; i < memberList.size(); i++) {
			Gym member = memberList.get(i);
			if (member.getNama().equalsIgnoreCase(namaCari)) {
				return member;
			}
		}

		System.out.println("Nama Member " + namaCari + " tidak ditemukan.");
		return null;
	}

	private Gym cariMemberByID() {
		System.out.println("Masukkan ID member kamu");
		System.out.println("Input : ");
		int memberID = scanner.nextInt();
		scanner.nextLine();

		for (int i = 0; i < memberList.size(); i++) {
			Gym member = memberList.get(i);
			if (member.getMemberID() == memberID) {
				return member;
			}
		}

		System.out.println("ID Member " + memberID + " tidak ditemukan.");
		return null;
	}

	private void tampilkanDataMember(Gym member) {
		System.out.println("\n=== Data Member Ditemukan ===");
		System.out.println("Nama Member : " + member.getNama());
		System.out.println("ID Member   : " + member.getMemberID());
		System.out.println("Sisa Hari   : " + member.getSisaHari() + " hari\n");
	}

	private void tawarkanMasukGym(Gym member) {
		if (activeMembers.contains(member)) {
			System.out.println("Member " + member.getNama() + " ditemukan, saat ini sedang berada di dalam Gym.");
			return;
		}
		if (waitingList.contains(member)) {
			System.out.println("Member " + member.getNama() + " sudah berada di Waiting List (Antrian ke-"
					+ (waitingList.indexOf(member) + 1) + ").");
			return;
		}

		if (activeMembers.size() < maxCapacity) {
			System.out.println("\nApakah anda ingin masuk? (Ya/Tidak)");
			System.out.print("Input : ");
			String lanjut = scanner.nextLine();

			if (lanjut.equalsIgnoreCase("Ya")) {
				activeMembers.add(member);
				System.out.println("Selamat datang di " + gymName + "!");
			} else {
				System.out.println("Member tidak jadi masuk. Proses selesai.");
			}
		} else {
			System.out.println("\nMaaf, " + gymName + " sedang penuh, anda tidak bisa masuk (Kapasitas Maks: "
					+ maxCapacity + ").");
			System.out.println("Apakah Anda ingin masuk ke Waiting List? (Ya/Tidak)");
			System.out.print("Input : ");
			String lanjut = scanner.nextLine();

			if (lanjut.equalsIgnoreCase("Ya")) {
				waitingList.add(member);
				System.out.println(
						member.getNama() + " telah ditambahkan ke Waiting List. Antrian ke-" + waitingList.size());
			} else {
				System.out.println("Member tidak jadi menunggu. Proses selesai.");
			}
		}
	}

	private void daftarMemberBaru() {
		System.out.println("=== Daftar Member ===");
		System.out.println("Pilih paket yang anda inginkan:");
		System.out.println("1. Harian (Rp.30.000)");
		System.out.println("2. Mingguan (Rp.150.000)");
		System.out.println("3. Bulanan (Rp.700.000)");
		System.out.println("Pilih: ");

		int pilihanMember = scanner.nextInt();
		scanner.nextLine();

		System.out.println("Nama Lengkap: ");
		String namaMember = scanner.nextLine();

		int newID = generateNewMemberID();
		int sisaHari = 0;
		int harga = 0;

		switch (pilihanMember) {
		case 1:
			sisaHari = 1;
			harga = 30000;
			break;
		case 2:
			sisaHari = 7;
			harga = 150000;
			break;
		case 3:
			sisaHari = 30;
			harga = 700000;
			break;
		default:
			System.out.println("Pilihan paket tidak valid. Pendaftaran dibatalkan.");
			return;
		}

		Gym newMember = new Gym(namaMember, newID, sisaHari);
		memberList.add(newMember);

		System.out.println("\n=== Pendaftaran Berhasil ===");
		System.out.println("Member: " + newMember.getNama());
		System.out.println("ID Baru Anda: " + newMember.getMemberID());
		System.out.println("Masa Aktif: " + newMember.getSisaHari() + " hari");
		System.out.printf("Total Bayar: Rp. %,d%n", harga);
		System.out.println("Selamat bergabung!");
	}

	private int generateNewMemberID() {
		int maxID = 0;
		for (int i = 0; i < memberList.size(); i++) {
			Gym member = memberList.get(i);
			if (member.getMemberID() > maxID) {
				maxID = member.getMemberID();
			}
		}
		return maxID + 1;
	}

	private void lihatMemberAktif() {
		if (activeMembers.isEmpty()) {
			System.out.println("Saat ini tidak ada member di dalam Gym.");
		} else {
			System.out.println("\n=== Member Aktif di " + gymName + " ===");
			System.out.println("Total Member Aktif: " + activeMembers.size());
			for (int i = 0; i < activeMembers.size(); i++) {
				Gym member = activeMembers.get(i);
				System.out.println((i + 1) + ". Nama: " + member.getNama() + " | ID: " + member.getMemberID());
			}
		}
	}

	private void keluarDariGym() {
		if (activeMembers.isEmpty()) {
			System.out.println("\nTidak ada member aktif yang bisa dikeluarkan.");
			return;
		}

		System.out.print("Masukkan ID member yang ingin keluar: ");
		int idKeluar = scanner.nextInt();
		scanner.nextLine();

		Gym memberKeluar = null;
		int indexKeluar = -1;

		for (int i = 0; i < activeMembers.size(); i++) {
			Gym member = activeMembers.get(i);
			if (member.getMemberID() == idKeluar) {
				memberKeluar = member;
				indexKeluar = i;
				break;
			}
		}

		if (memberKeluar != null) {
			activeMembers.remove(indexKeluar);
			System.out.println(memberKeluar.getNama() + " dengan ID: " + idKeluar + " telah berhasil keluar.");

			if (!waitingList.isEmpty()) {
				Gym nextMember = waitingList.remove(0);
				activeMembers.add(nextMember);
				System.out.println("\n=== Peringantan Antrian ===");
				System.out.println(nextMember.getNama() + " (ID: " + nextMember.getMemberID()
						+ ") dari Waiting List dipersilakan MASUK!");
			}
		} else {
			System.out.println("Error: ID " + idKeluar + " tidak ditemukan dalam daftar member aktif.");
		}
	}

	private void lihatWaitingList() {
		System.out.println("\n=== Waiting List di " + gymName + " ===");
		if (waitingList.isEmpty()) {
			System.out.println("Waiting List kosong, tidak ada yang sedang menunggu.");
		} else {
			System.out.println("Total Antrian: " + waitingList.size());
			for (int i = 0; i < waitingList.size(); i++) {
				Gym member = waitingList.get(i);
				System.out.println((i + 1) + ". Nama: " + member.getNama() + " | ID: " + member.getMemberID());
			}
		}
	}

	private void lihatSemuaMember() {
		System.out.println("Mau ditampilkan berdasarkan apa?");
		System.out.println("1. ID");
		System.out.println("2. Nama");
		System.out.println("3. Sisa Hari");
		int pilihan = scanner.nextInt();
		scanner.nextLine();

		switch (pilihan) {
		case 1:
			sortByID();
			break;
		case 2:
			sortByNama();
			break;
		case 3:
			sortBySisaHari();
			break;
		default:
			System.out.println("Pilihan Salah.");
			break;
		}
	}

	private void sortByID() {
		System.out.println("\n=== Daftar Semua Member (Berdasarkan ID) ===");
		bubbleSortByID();
		displayAllMembers();
	}

	private void sortByNama() {
		System.out.println("\n=== Daftar Semua Member (Berdasarkan Nama: A-Z) ===");
		bubbleSortByNama();
		displayAllMembers();
	}

	private void sortBySisaHari() {
		System.out.println("\n=== Daftar Semua Member (Berdasarkan Sisa Hari) ===");
		bubbleSortBySisaHari();
		displayAllMembers();
	}

	private void bubbleSortByID() {
		int n = memberList.size();
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				Gym memberA = memberList.get(j);
				Gym memberB = memberList.get(j + 1);
				if (memberA.getMemberID() > memberB.getMemberID()) {
					memberList.set(j, memberB);
					memberList.set(j + 1, memberA);
				}
			}
		}
	}

	private void bubbleSortByNama() {
		int n = memberList.size();
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				Gym memberA = memberList.get(j);
				Gym memberB = memberList.get(j + 1);
				if (memberA.getNama().compareTo(memberB.getNama()) > 0) {
					memberList.set(j, memberB);
					memberList.set(j + 1, memberA);
				}
			}
		}
	}

	private void bubbleSortBySisaHari() {
		int n = memberList.size();
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				Gym memberA = memberList.get(j);
				Gym memberB = memberList.get(j + 1);
				if (memberA.getSisaHari() > memberB.getSisaHari()) {
					memberList.set(j, memberB);
					memberList.set(j + 1, memberA);
				}
			}
		}
	}

	private void displayAllMembers() {
		for (int i = 0; i < memberList.size(); i++) {
			Gym member = memberList.get(i);
			System.out.println((i + 1) + ". ID: " + member.getMemberID() + " | Nama: " + member.getNama()
					+ " | Sisa Hari: " + member.getSisaHari());
		}
	}
}