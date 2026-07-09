package Tugas;

public class Order {
	String namaCust;
	int notable;
	String pesanan;
	int qty;
	
	public Order(String namaCust, int notable, String pesanan, int qty) {
		this.namaCust = namaCust;
		this.notable = notable;
		this.pesanan = pesanan;
		this.qty = qty;
	}
	
	public void printOrder() {
		System.out.println("Nama: " + this.namaCust + ", Meja: " + this.notable + ", Pesanan: " + this.pesanan + ", Jumlah: " + this.qty);
	}

}
