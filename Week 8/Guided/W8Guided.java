package Tugas;

public class W8Guided {
	
	// Fungsi untuk Menukar dua elemen Array
	public static void tukar(int[] numbers, int i) {
		int arrPertama = numbers[i];
		int arrKedua = numbers[i - 1];
		// Tukar
		numbers[i] = arrKedua;
		numbers[i-1] = arrPertama;
	}
	
	// Fungsi untuk Melakukan Bubble Sort
	public static void bubbleSort(int numbers[]) {
		for (int putaran = 1; putaran < numbers.length; putaran++) {
			for (int i = numbers.length - 1; i >= putaran; i--) {
				if (numbers[i-1] > numbers[i]) {
					tukar(numbers, i);
				}
			}
		}
	}

	public static void printArrays(int numbers[]) {
		for (int i = 0; i < numbers.length; i++) {
			System.out.printf("%-5d", numbers[i]);
			if ((i + 1) % 20 == 0) {
				System.out.println();
			}
		}
	}

	public static void main(String[] args) {
		int numbers[] = { 500, 2023, 8761, 1500, 2000, 980, 7320, 1111, 6578, 3201, 300, 7891, 1234, 3456, 1009, 450,
				876, 9000, 6781, 2300, 700, 8500, 10000, 6430, 3111, 5555, 2222, 8769, 9999, 732, 543, 678, 2345, 4532,
				1235, 7654, 4321, 8900, 3000, 2100 };

		// Print Unsorted Numbers
		System.out.println("Print Unsorted Numbers");
		printArrays(numbers);
		System.out.println();

		// Print Bubble Sort Numbers
		System.out.println("Print Bubble Sort Numbers");
		bubbleSort(numbers);
		printArrays(numbers);
		System.out.println();

	}

}
