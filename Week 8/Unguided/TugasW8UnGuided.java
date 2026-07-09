package Tugas;

public class TugasW8UnGuided {

	public static int doInsertionSort(int[] numbers) {
		int i, j, temp;
		int steps = 0;
		for (i = 1; i < numbers.length; i++) {
			temp = numbers[i];
			j = i - 1;
			while (j >= 0 && temp < numbers[j]) {
				numbers[j + 1] = numbers[j];
				j = j - 1;
				steps++;

			}
			numbers[j + 1] = temp;
			steps++;
		}

		return steps;

	}

	public static void tampilkanArray(int[] numbers) {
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
		tampilkanArray(numbers);
		System.out.println();

		// Print Insertion Sort Numbers
		System.out.println("Print Insertion Sort Numbers");
		long insertionStartTime = System.nanoTime();
		int insertionSteps = doInsertionSort(numbers);
		long insertionEndTime = System.nanoTime();
		
		tampilkanArray(numbers);
		System.out.println("Insertion Sort Steps: " + insertionSteps + " Steps");
		System.out.println("Insertion Sort Time Elapsed: " + (insertionEndTime - insertionStartTime) + " nanoseconds\n");

	}

}
