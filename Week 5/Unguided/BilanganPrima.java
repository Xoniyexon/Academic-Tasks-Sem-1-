package Tugas;

public class BilanganPrima {

	public static void main(String[] args) {
		// Prima mulai dri angka 2
		for(int i = 2; i <=100; i++) {
			boolean angkaPrima = true;
			
			// Cek Semua bilangan dari 2 sampai i-1
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					angkaPrima = false;
					break;
				}
			
	
			}
			
		if (angkaPrima) {
			System.out.println(i);
		}
		}

	}

}
