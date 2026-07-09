package Tugas;

public class TugasW7Guided {

	public static void main(String[] args) {
		int numbers[] = {94, 21, 94, 66, 70, 26, 80, 50, 59, 66, 79, 82, 91, 71, 24, 31, 82, 73, 5, 64};
		
		// Nilai Minimum
		int minimumNumbers = numbers[0];
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] < minimumNumbers) {
				minimumNumbers = numbers[i];
			}
		}
		System.out.println("Minimum: " + minimumNumbers);
		
		// Nilai Maximum
		int maximumNumbers = numbers[0];
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] > maximumNumbers) {
				maximumNumbers = numbers[i];
			}
		}
		System.out.println("Maximum: " + maximumNumbers);
		
		// Nilai Total
		int total = 0;
		for (int i = 0; i<numbers.length; i++) {
			total += numbers[i];
		}
		System.out.println("Sum: " + total);
		
		// Nilai Rata-Rata
		double average = (double) total/numbers.length;
		System.out.printf("Average: %.2f\n", average);
		
		
	}

}
