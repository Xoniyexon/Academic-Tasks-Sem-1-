package abacd;

public class Gym {
	private String nama;
	private int memberID;
	private int sisaHari;
	
	public Gym(String nama, int memberID, int sisaHari) {
	this.nama = nama;
	this.memberID = memberID;
	this.sisaHari = sisaHari;
	}
	
    public String getNama() {
        return nama;
    }

    public int getMemberID() {
        return memberID;
    }

    public int getSisaHari() {
        return sisaHari;
    }
}
