package Tugas;

import java.util.Scanner;

public class KlasifikasiHewanBagian2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// User Input
		System.out.println("Is the animal a mammal? (true/false):" );
		boolean isMammal = scanner.nextBoolean();
		System.out.println("Does the animal live in water? (true/false): ");
		boolean liveInWater = scanner.nextBoolean();
		System.out.println("Can the animal fly? (true/false): ");
		boolean canFly = scanner.nextBoolean();
		System.out.println("Enter the average lifespan of the animal (in years): ");
		int averageLifespan = scanner.nextInt();
		
		// Close Scanner
		scanner.close();
		
		// Pernyataan If
		if (isMammal && liveInWater && averageLifespan > 20) {
            System.out.println("The animal is classified as: Whale");
        } else if (isMammal && !liveInWater && canFly && averageLifespan < 20) {
            System.out.println("The animal is classified as: Bat");
        } else if (isMammal && !liveInWater && !canFly && averageLifespan > 10) {
            System.out.println("The animal is classified as: Land Mammal");
        } else if (!isMammal && canFly && averageLifespan < 15) {
            System.out.println("The animal is classified as: Bird");
        } else if (!isMammal && !canFly && liveInWater && averageLifespan > 5) {
            System.out.println("The animal is classified as: Fish");
        } else {
            System.out.println("The animal is classified as: Other Animal");
        }

			
			

	}

}
