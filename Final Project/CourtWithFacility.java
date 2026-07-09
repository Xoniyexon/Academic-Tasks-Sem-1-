package abacd;

public class CourtWithFacility extends Sport {
    protected int biayaFasilitas;

    public CourtWithFacility(int hargaPerJam, int jamBuka, int jamTutup, int biayaFasilitas) {
        super(hargaPerJam, jamBuka, jamTutup);
        this.biayaFasilitas = biayaFasilitas;
    }

    public int getBiayaFasilitas() {
        return biayaFasilitas;
    }

    @Override
    public int getHargaPerJam() {
        return super.getHargaPerJam() + biayaFasilitas;
    }
}