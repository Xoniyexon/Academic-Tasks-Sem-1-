package Tugas;

import java.util.Scanner;

public class RekomendasiAktivitas {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// User Input
		System.out.println("Enter the type of weather (Sunny, Rainy, Snowy, Cloudy): ");
		String weather = scanner.nextLine();
		System.out.println("Enter the current temperature (in Celcius): ");
		int temperature = scanner.nextInt();
		scanner.nextLine(); 
		System.out.println("Enter the preference for activities (Indoor/Outdoor): ");
		String preference = scanner.nextLine();
		
		scanner.close();
		
		// Switch Case
        switch (weather) {
        case "Sunny":
            if (preference.equalsIgnoreCase("Outdoor")) {
                if (temperature > 25) {
                    System.out.println("Recommended Activity: Go swimming!");
                } else {
                    System.out.println("Recommended Activity: Go for a walk.");
                }
            } else if (preference.equalsIgnoreCase("Indoor")) {
                if (temperature > 25) {
                    System.out.println("Recommended Activity: Visit a greenhouse.");
                } else {
                    System.out.println("Recommended Activity: Visit an art gallery.");
                }
            }
            break;

        case "Rainy":
            if (preference.equalsIgnoreCase("Outdoor")) {
                System.out.println("Recommended Activity: Wear a raincoat and enjoy a rain walk.");
            } else if (preference.equalsIgnoreCase("Indoor")) {
                if (temperature > 25) {
                    System.out.println("Recommended Activity: Visit a museum.");
                } else {
                    System.out.println("Recommended Activity: Stay cozy and read a book.");
                }
            }
            break;

        case "Snowy":
            if (preference.equalsIgnoreCase("Outdoor")) {
                if (temperature > 25) {
                    System.out.println("Recommended Activity: Go skiing!");
                } else {
                    System.out.println("Recommended Activity: Build a snowman.");
                }
            } else if (preference.equalsIgnoreCase("Indoor")) {
                System.out.println("Recommended Activity: Enjoy watching snowfall from a café.");
            }
            break;

        case "Cloudy":
            if (preference.equalsIgnoreCase("Outdoor")) {
                if (temperature > 25) {
                    System.out.println("Recommended Activity: Take photographs outdoors.");
                } else {
                    System.out.println("Recommended Activity: Enjoy a nature hike.");
                }
            } else if (preference.equalsIgnoreCase("Indoor")) {
                System.out.println("Recommended Activity: Enjoy a movie day at home.");
            }
            break;
            
        }
	}
}
	

