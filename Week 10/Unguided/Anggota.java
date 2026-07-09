package Tugas;

import java.util.ArrayList;

public class Anggota {
	private String nama;
	private String idAnggota;
	private String email;
	private ArrayList<Buku> daftarBukuPinjaman = new ArrayList<>();

	// Getter dan Setter
	public String getNama() {
		return nama;
	}

	public void setNama(String nama) {
		this.nama = nama;
	}

	public String getIdAnggota() {
		return idAnggota;
	}

	public void setIdAnggota(String idAnggota) {
		this.idAnggota = idAnggota;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	// Tambah buku ke daftar pinjaman
	public void pinjamBuku(Buku buku) {
		daftarBukuPinjaman.add(buku);
	}

	// Tampilkan daftar buku yang dipinjam
	public void tampilkanBukuPinjaman() {
		for (Buku buku : daftarBukuPinjaman) {
			System.out
					.println("- " + buku.getJudul() + " oleh " + buku.getPenulis());
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
