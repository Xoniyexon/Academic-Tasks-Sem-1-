package Tugas;

import java.util.Scanner;

public class TugasW4Guided {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		// User Input
		System.out.println("Is the animal a mammal? (true/false) : ");
		boolean isMammal = scanner.nextBoolean();
		System.out.println("Is the animal live in water? (true/false) : ");
		boolean liveInWater = scanner.nextBoolean();
		System.out.println("Can the animal fly? (true/false) : ");
		boolean canFly = scanner.nextBoolean();
		
		// Close Scanner
		scanner.close();
		
		// Declare "category" is a String, so that it can be a variable inside if, and Switch Case can read
		String category = "";
		
		// Category
		if(isMammal){
			if(liveInWater){
				category = "Whale";
			}	
		
			else if(canFly){
				category = "Bat";
			}
			
			else{
				category = "Land Mammal";
			}
		}
		else {
			if(canFly) {
				category = "Bird";
			}
			else if(liveInWater) {
				category = "Fish";
			}
			else {
				category = "Other Animal";
			}
		}		
		
		// Switch Case (Output)
		switch(category) {
			case "Whale":
				System.out.println("The animal is classified as: Whale");
				break;
			case "Bat":
				System.out.println("The animal is classified as: Bat");
				break;
			case "Land Mammal":
				System.out.println("The animal is classified as: Land Mammal");
				break;
			case "Bird":
				System.out.println("The animal is classified as: Bird");	
				break;		
			case "Fish":
				System.out.println("The animal is classified as: Fish");			
				break;
			case "Other Animal":
				System.out.println("The animal is classified as: Other Animal");
				break;
		}
		}
	}
			

				
	
