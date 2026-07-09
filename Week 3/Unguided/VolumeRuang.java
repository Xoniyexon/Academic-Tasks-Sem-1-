package Tugas;

public class VolumeRuang {

	public static void main(String[] args) {
		
		// Ukuran Office Room (Semua dalam Meter)
		int vPanjangOR = 8;
		int vLebarOR = 6;
		int vTinggiOR = 3;
		System.out.println("Office Room : ");
		
		// Perhitungan Luas
		double vLuasOR = (vPanjangOR * vLebarOR);
		System.out.printf("Area: %.1f square meters\n", vLuasOR);
		
		// Perhitungan Volume
		double vVolumeOR = (vLuasOR * vTinggiOR);
		System.out.printf("Volume: %.1f cubic meters\n", vVolumeOR);
		
		// Spasi
		System.out.println();
		
		
		// Ukuran Meeting Room (Semua dalam Meter)
		double vPanjangMR = 12;
		double vLebarMR = 10;
		double vTinggiMR = 3.5;
		System.out.println("Meeting Room:");
		
		// Perhitungan Luas
		double vLuasMR = (vPanjangMR * vLebarMR);
		System.out.printf("Area: %.1f square meters\n", vLuasMR);
		
		// Perhitungan Volume
		double vVolumeMR = (vLuasMR * vTinggiMR);
		System.out.printf("Volume: %.1f cubic meters\n", vVolumeMR);
		
		// Spasi
		System.out.println();
		
		
		// Ukuran Break Room (Semua dalam Meter)
		double vPanjangBR = 6;
		double vLebarBR = 5;
		double vTinggiBR = 2.8;
		
		// Perhitungan Luas
		double vLuasBR = (vPanjangBR * vLebarBR);
		System.out.printf("Area: %.1f square meters\n", vLuasBR);
		
		// Perhitungan Volume
		double vVolumeBR = (vLuasBR * vTinggiBR);
		System.out.printf("Volume: %.1f cubic  meters\n", vVolumeBR);
		
		
	
		
	}

}
