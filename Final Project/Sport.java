package abacd;

public class Sport {
    private int hargaPerJam;
    private int jamBuka;
    private int jamTutup;

    public Sport(int hargaPerJam, int jamBuka, int jamTutup) {
        this.hargaPerJam = hargaPerJam;
        this.jamBuka = jamBuka;
        this.jamTutup = jamTutup;
    }

    public int getHargaPerJam() {
        return hargaPerJam;
    }

    public int getJamBuka() {
        return jamBuka;
    }

    public int getJamTutup() {
        return jamTutup;
    }
}
