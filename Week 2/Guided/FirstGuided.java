package ABC;

import java.util.Scanner;

public class FirstGuided {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println();
		
		//Existing Menu
		System.out.println(">> EXISTING MENU <<");
		//Column Titles
		System.out.printf("%-20s%8s%8s%8s\n", "Item", "Small", "Medium", "Large");
		
		//Menu & Size
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Espresso", 2.50, 3.00, 3.50);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Cappucino", 3.00, 3.50, 4.00);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Latte", 3.25, 3.75, 4.25);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Mocha", 3.00, 3.75, 4.25);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Americano", 2.00, 2.50, 3.00);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Macchiato", 2.75, 3.25, 3.75);
		
		
		Scanner scanner = new Scanner (System.in);
		System.out.println("Please enter the price for Algo Coffe (Small) : ");
		Double small = scanner.nextDouble();
		
		System.out.println("Please enter the price for Algo Coffe (Medium): ");
		Double medium = scanner.nextDouble();
		
		System.out.println("Please enter the price for Algo Coffe (Large): ");
		Double large = scanner.nextDouble();
		
		System.out.println();
		
		//Updated Menu
		System.out.println(">> UPDATED MENU <<");
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Espresso", 2.50, 3.00, 3.50);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Cappucino", 3.00, 3.50, 4.00);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Latte", 3.25, 3.75, 4.25);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Mocha", 3.00, 3.75, 4.25);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Americano", 2.00, 2.50, 3.00);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Macchiato", 2.75, 3.25, 3.75);
		System.out.printf("%-20s%8.2f%8.2f%8.2f\n", "Algo Coffe", small, medium, large);
		
		
		
		
	}

}
