package Tugas;

public class TugasW5Guided {

	public static void main(String[] args) {
		// Perulangan dari 1 = 30
		for (int i = 1; i<=30; i++) {
			// Cek apakah i habis dibagi 3 dan 5
			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println("FizzBuzz");
			}
			// Cek apakah i habis dibagi 3
			else if (i % 3 == 0) {
				System.out.println("Fizz");
			}
			// Cek apakah i habis dibagi 5
			else if (i % 5 == 0) {
				System.out.println("Buzz");
			}
			// Kalau bukan ketiganya, keluarkan angkanya
			else {
				System.out.println(i);
			}
		}
			


	}

}
