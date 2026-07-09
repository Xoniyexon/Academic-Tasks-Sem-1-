package Tugas;

public class OddEvenNumbers {
	
	public static void printArrays(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + ", ");
		}
		System.out.println();
	}
	

	public static void main(String[] args) {
		// Array
		int numbers[] = {94, 21, 94, 66, 70, 26, 80, 50, 59, 66, 79, 82, 91, 71, 24, 31, 82, 73, 5, 64};
		
		// All Arrays
		System.out.println("All Arrays: ");
		printArrays(numbers);
		
		
		// Even and Odd Number Count
		int evenCount = 0;
		int oddCount = 0;
		for (int i = 0; i < numbers.length; i++)
			if(numbers[i] % 2 == 0) {
				evenCount++;		
			} else {
				oddCount++;
			}
		
		
		// Showing Even and Odd Numbers
		int evenNumbers[] = new int[evenCount];
		int oddNumbers[] = new int[oddCount];
			
		int evenIndex = 0;
		int oddIndex = 0;
		
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] % 2 == 0) {
				evenNumbers[evenIndex] = numbers[i];
				evenIndex++;
			} else {
				oddNumbers[oddIndex] = numbers[i];
				oddIndex++;
			}
		}
			
		// Showing Even Numbers Count
		System.out.println("Even Numbers Count: " + evenCount);
		
		// Showing Even Numbers
		printArrays(evenNumbers);
		
		// Showing Odd Numbers Count
		System.out.println("Odd Numbers Count: " + oddCount);
		
		// Showing Odd Numbers
		printArrays(oddNumbers);
		

	}

}
