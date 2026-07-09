package Tugas;

public class Mobil {
	

	private String warna;
	private String merk;
	private int tahunProduksi;
	
	public String getWarna() {
		return warna;
	}
	
	public void setWarna (String warna) {
		this.warna = warna;
	}
	
	public String getMerk() {
		return merk;
	}
	
	public void setMerk (String merk) {
		this.merk = merk;
	}
	
	public int getTahunProduksi() {
		return tahunProduksi;
	}
	
	public void setTahunProduksi(int tahunProduksi) {
		this.tahunProduksi = tahunProduksi;
	}
	
	public void tampilkanInfo() {
		System.out.println("Warna: " + warna);
		System.out.println("Merk: " + merk);
		System.out.println("Tahun Produksi: " + tahunProduksi);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
