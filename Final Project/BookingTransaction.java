package abacd;

public class BookingTransaction {
	private String namaOlahraga;
	private int nomorLapangan;
	private int mulaiJam;
	private int totalJam;
	private int totalHarga;
	private String metodePembayaran;

	public BookingTransaction(String namaOlahraga, int nomorLapangan, int mulaiJam, int totalJam, int totalHarga,
			String metodePembayaran) {
		this.namaOlahraga = namaOlahraga;
		this.nomorLapangan = nomorLapangan;
		this.mulaiJam = mulaiJam;
		this.totalJam = totalJam;
		this.totalHarga = totalHarga;
		this.metodePembayaran = metodePembayaran;
	}

	public String getNamaOlahraga() {
		return namaOlahraga;
	}

	public int getNomorLapangan() {
		return nomorLapangan;
	}

	public int getMulaiJam() {
		return mulaiJam;
	}

	public int getTotalJam() {
		return totalJam;
	}

	public int getSelesaiJam() {
		return mulaiJam + totalJam;
	}

	public int getTotalHarga() {
		return totalHarga;
	}

	public String getMetodePembayaran() {
		return metodePembayaran;
	}
}