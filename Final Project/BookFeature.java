package abacd;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class BookFeature {

	Scanner scanner = new Scanner(System.in);

	public static List<CancelBooking> canceledBookingStack = new ArrayList<>();
	public static List<BookingTransaction> transactionHistory = new ArrayList<>();

	public static List<Integer> badmintonLapangan1BookedHours = new ArrayList<>();
	public static List<Integer> badmintonLapangan2BookedHours = new ArrayList<>();

	public static List<Integer> basketLapangan1BookedHours = new ArrayList<>();
	public static List<Integer> basketLapangan2BookedHours = new ArrayList<>();

	public static List<Integer> futsalLapangan1BookedHours = new ArrayList<>();
	public static List<Integer> futsalLapangan2BookedHours = new ArrayList<>();

	public static List<Integer> minsocLapangan1BookedHours = new ArrayList<>();
	public static List<Integer> minsocLapangan2BookedHours = new ArrayList<>();

	public static List<Integer> padelLapangan1BookedHours = new ArrayList<>();
	public static List<Integer> padelLapangan2BookedHours = new ArrayList<>();

	public void prosesBooking(Sport sport, String namaOlahraga, int nomorLapangan) {

		int mulaiJam, totalJam, selesaiJam;

		while (true) {
			System.out.println("Main dari jam berapa?");
			mulaiJam = scanner.nextInt();
			scanner.nextLine();

			System.out.println("Main berapa jam?");
			totalJam = scanner.nextInt();
			scanner.nextLine();

			selesaiJam = mulaiJam + totalJam;

			if (mulaiJam < sport.getJamBuka()) {
				System.out.println("Lapangan buka jam " + sport.getJamBuka() + ". Tidak boleh mulai sebelum jam buka.");
				continue;
			}

			if (selesaiJam > sport.getJamTutup()) {
				System.out.println(
						"Lapangan tutup jam " + sport.getJamTutup() + ". Tidak boleh selesai lewat jam tutup.");
				continue;
			}

			List<Integer> bookedHours = getBookedHoursList(namaOlahraga, nomorLapangan);

			if (isTimeSlotBooked(bookedHours, mulaiJam, selesaiJam)) {
				System.out.println("Maaf, waktu tersebut sudah dibooking oleh orang lain.");
				System.out.println("Silakan pilih waktu lain.");
				continue;
			}
			break;
		}

		int totalHarga = totalJam * sport.getHargaPerJam();

		if (sport instanceof CourtWithFacility) {
			CourtWithFacility court = (CourtWithFacility) sport;
			int biayaFasilitas = court.getBiayaFasilitas();
			int hargaDasarPerJam = sport.getHargaPerJam() - biayaFasilitas;

			System.out.println("\n=== Rincian Biaya ===");
			System.out.printf("Harga Dasar (%s) per jam : Rp. %,d%n", namaOlahraga, hargaDasarPerJam);

			if (biayaFasilitas > 0) {
				System.out.printf("Biaya Fasilitas per jam      : Rp. %,d%n", biayaFasilitas);
			}

			System.out.println("---------------------------------------------");
			System.out.printf("Harga Total per jam          : Rp. %,d%n", sport.getHargaPerJam());
			System.out.printf("Durasi Main                  : %d jam%n", totalJam);
			System.out.printf("TOTAL TAGIHAN                : Rp. %,d%n", totalHarga);
		} else {
			System.out.println("Anda main selama " + totalJam + " jam.");
			System.out.println("Total harga: Rp. " + totalHarga);
		}

		String metodePembayaran = "";
		while (true) {
			System.out.println("\n=== Metode Pembayaran ===");
			System.out.println("1. QRIS (QR Code)");
			System.out.println("2. Cash (Tunai)");
			System.out.print("Pilih metode (1/2): ");
			String pilihanBayar = scanner.nextLine();

			if (pilihanBayar.equals("1")) {
				metodePembayaran = "QRIS";
				System.out.println("Anda memilih pembayaran dengan QRIS.");
				System.out.println("Silakan scan QR Code untuk melakukan pembayaran sebesar Rp. " + totalHarga);
				break;
			} else if (pilihanBayar.equals("2")) {
				metodePembayaran = "Cash";
				System.out.println("Anda memilih pembayaran dengan Cash (Tunai).");
				System.out.println("Total Harga: " + totalHarga);
				System.out.println("Masukkan uang anda : ");
				int harga = scanner.nextInt();
				scanner.nextLine();
				if (harga == totalHarga) {
					break;
				} else if (harga < totalHarga) {
					System.out.println("Uang tidak cukup.");
					continue;
				} else if (harga > totalHarga) {
					System.out.println("Anda membayar sebanyak Rp." + harga + ". Kembalian anda sebanyak Rp."
							+ (harga - totalHarga));
				}
				break;
			} else {
				System.out.println("Pilihan tidak valid. Silakan pilih 1 atau 2.");
			}
		}

		System.out.println("Konfirmasi Pembayaran? (Yes/No)");
		String konfirmasi = scanner.nextLine();

		if (konfirmasi.equalsIgnoreCase("Yes")) {
			List<Integer> bookedHours = getBookedHoursList(namaOlahraga, nomorLapangan);
			for (int i = mulaiJam; i < selesaiJam; i++) {
				bookedHours.add(i);
			}

			BookingTransaction newTransaction = new BookingTransaction(namaOlahraga, nomorLapangan, mulaiJam, totalJam,
					totalHarga, metodePembayaran);
			transactionHistory.add(newTransaction);

			System.out.println("Pembayaran Berhasil! Lapangan Berhasil Dibooking.");
			System.out.printf("Booking: %s Lapangan %d%n", namaOlahraga, nomorLapangan);
			System.out.printf("Waktu: Jam %02d:00 - %02d:00%n", mulaiJam, selesaiJam);
		} else {
			System.out.println("Pembayaran Ditunda, Lapangan Belum Berhasil Dibooking.");
		}
	}

	private boolean isTimeSlotBooked(List<Integer> bookedHours, int mulaiJam, int selesaiJam) {
		for (int i = mulaiJam; i < selesaiJam; i++) {
			if (bookedHours.contains(i)) {
				return true;
			}
		}
		return false;
	}

	private List<Integer> getBookedHoursList(String namaOlahraga, int nomorLapangan) {
		if (namaOlahraga.equalsIgnoreCase("Badminton")) {
			if (nomorLapangan == 1)
				return badmintonLapangan1BookedHours;
			else
				return badmintonLapangan2BookedHours;
		} else if (namaOlahraga.equalsIgnoreCase("Basket")) {
			if (nomorLapangan == 1)
				return basketLapangan1BookedHours;
			else
				return basketLapangan2BookedHours;
		} else if (namaOlahraga.equalsIgnoreCase("Futsal")) {
			if (nomorLapangan == 1)
				return futsalLapangan1BookedHours;
			else
				return futsalLapangan2BookedHours;
		} else if (namaOlahraga.equalsIgnoreCase("Mini Soccer")) {
			if (nomorLapangan == 1)
				return minsocLapangan1BookedHours;
			else
				return minsocLapangan2BookedHours;
		} else if (namaOlahraga.equalsIgnoreCase("Padel")) {
			if (nomorLapangan == 1)
				return padelLapangan1BookedHours;
			else
				return padelLapangan2BookedHours;
		}
		return new ArrayList<>(); // Default empty list
	}

	public void displayTransactionHistory() {
		System.out.println("\n=== Riwayat Booking Lapangan ===");
		if (transactionHistory.isEmpty()) {
			System.out.println("Belum ada transaksi booking yang berhasil.");
			return;
		}

		for (int i = 0; i < transactionHistory.size(); i++) {
			BookingTransaction tx = transactionHistory.get(i);
			System.out.println("-------------------------------------");
			System.out.println("Transaksi ke-" + (i + 1));
			System.out.printf("Olahraga/Lapangan : %s Lapangan %d%n", tx.getNamaOlahraga(), tx.getNomorLapangan());
			System.out.printf("Waktu Main        : Jam %02d:00 - %02d:00 (%d jam)%n", tx.getMulaiJam(),
					tx.getSelesaiJam(), tx.getTotalJam());
			System.out.printf("Total Harga       : Rp. %,d%n", tx.getTotalHarga());
			System.out.printf("Metode Pembayaran : %s%n", tx.getMetodePembayaran());
			System.out.println("-------------------------------------");
		}
	}

	public void cancelBooking() {
		System.out.println("\n=== Pembatalan Booking ===");
		System.out.println("Masukkan Nama Olahraga yang dibooking:");
		String namaOlahraga = scanner.nextLine();

		System.out.println("Nomor Lapangan (1 atau 2):");
		int nomorLapangan = scanner.nextInt();
		scanner.nextLine();

		System.out.println("Jam Mulai Booking:");
		int mulaiJam = scanner.nextInt();
		scanner.nextLine();

		System.out.println("Total Jam Booking:");
		int totalJam = scanner.nextInt();
		scanner.nextLine();

		int selesaiJam = mulaiJam + totalJam;

		List<Integer> bookedHours = getBookedHoursList(namaOlahraga, nomorLapangan);

		for (int i = mulaiJam; i < selesaiJam; i++) {
			if (!bookedHours.contains(i)) {
				System.out.println("Pembatalan Gagal: Jam " + i + ":00 - " + (i + 1) + ":00 belum dibooking.");
				return;
			}
		}

		for (int i = mulaiJam; i < selesaiJam; i++) {
			bookedHours.remove(Integer.valueOf(i));
		}

		CancelBooking record = new CancelBooking(namaOlahraga, nomorLapangan, mulaiJam, totalJam);

		canceledBookingStack.add(record);

		System.out.println("Pembatalan Berhasil!");
		System.out.println("Booking " + namaOlahraga + " Lapangan " + nomorLapangan + " Jam " + mulaiJam + ":00 - "
				+ selesaiJam + ":00 berhasil dibatalkan.");
		System.out.println("Anda dapat memulihkannya (Redo) dengan memilih opsi Redo Pembatalan.");
	}

	public void redoLastCancellation() {
		System.out.println("\n=== Batalkan Pembatalan Booking Terakhir ===");

		if (canceledBookingStack.isEmpty()) {
			System.out.println("Tidak ada riwayat pembatalan booking untuk diulang.");
			return;
		}

		int lastIndex = canceledBookingStack.size() - 1;
		CancelBooking record = canceledBookingStack.remove(lastIndex);

		String sportName = record.getNamaOlahraga();
		int courtNum = record.getNomorLapangan();
		int start = record.getMulaiJam();
		int end = record.getSelesaiJam();
		int totalJam = record.getTotalJam();

		List<Integer> bookedHours = getBookedHoursList(sportName, courtNum);

		if (isTimeSlotBooked(bookedHours, start, end)) {
			System.out
					.println("Gagal Redo, Slot jam " + start + ":00 - " + end + ":00 sudah dibooking oleh orang lain.");
			canceledBookingStack.add(record);
		} else {
			for (int i = start; i < end; i++) {
				bookedHours.add(i);
			}
			System.out.println("Redo Berhasil!");
			System.out.println("Booking " + sportName + " Lapangan " + courtNum + " Jam " + start + ":00 - " + end
					+ ":00 telah dipulihkan.");
			System.out.println("Total durasi yang dipulihkan: " + totalJam + " jam.");
		}
	}
}