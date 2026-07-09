package Tugas;

import java.util.Scanner;

public class PenganalisisPiramidaMesir {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Input User
		System.out.println("Enter the lenght of the pyramid (in meters): ");
		double vPyramidLength = scanner.nextDouble();
		System.out.println("Enter the width of the pyramid (in meters): ");
		double vPyramidWidth = scanner.nextDouble();
		System.out.println("Enter the height of the pyramid (in meters): ");
		double vPyramidHeight = scanner.nextDouble();

		scanner.close();
		
		// Perhitungan Volume
		double vPyramidVolume = (vPyramidLength * vPyramidWidth * vPyramidHeight) / 3;
		System.out.printf("The volume of the pyramid is: %.10f cubic meters\n", vPyramidVolume);
		
		// Perhitungan kurang dari 100
		System.out.printf("Is the room volume less than 100 cubic meters? %b\n", vPyramidVolume < 100);
		
		// Perhitungan Lebih dari 100 tapi Kurang dari 1000
		System.out.printf("Does the room volume exceed 100 cubic meters but less than 1000 cubic meters? %b\n", vPyramidVolume > 100 && vPyramidVolume < 1000);
		
		
		
	}

}
