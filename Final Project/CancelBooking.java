package abacd;

public class CancelBooking {
    private String namaOlahraga;
    private int nomorLapangan;
    private int mulaiJam;
    private int totalJam; 
    
    public CancelBooking(String namaOlahraga, int nomorLapangan, int mulaiJam, int totalJam) {
        this.namaOlahraga = namaOlahraga;
        this.nomorLapangan = nomorLapangan;
        this.mulaiJam = mulaiJam;
        this.totalJam = totalJam;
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
}