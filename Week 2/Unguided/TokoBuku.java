package Tugas;

import java.util.Scanner;

public class TokoBuku {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner (System.in);
		
		//ORDERED BOOKS AND PENCILS
		System.out.println(">> THE INPUT <<");
			
		System.out.printf("Enter the number of books purchased: ");
		int numBooks = scanner.nextInt();
		
		System.out.println("Enter the number of pencils purchased: ");
		int numPencils = scanner.nextInt();
	
		System.out.println();
		
		
		
		//TOTAL PRICE BEFORE TAX
		double priceBook = 5000;
		double pricePencil = 2000;
		
		double totalPrice = (numBooks * priceBook) + (numPencils * pricePencil);
			
		//OUTPUT
		System.out.print(">> TOTAL PRICE BEFORE TAX <<\n");
		System.out.printf("Total price before tax: IDR%.2f\n", totalPrice);
		
		System.out.println();
	
		
		
		//TOTAL PRICE AFTER TAX 
		double tax = (totalPrice * 0.10);
		double totalWithTax = (totalPrice + tax);
		
		//OUTPUT
		System.out.print(">> TOTAL PRICE AFTER TAX <<\n");
		System.out.printf("Total price after adding 10%% tax: IDR%.2f\n", totalWithTax);
		
		System.out.println();
		
		
		
		//CUSTOMER'S CASH MONEY
		System.out.println(">> INPUT THE CUSTOMER'S CASH MONEY <<");
		System.out.printf ("Enter the customer's cash money: \n");
		
		//OUTPUT
		double cashMoney = scanner.nextDouble();
		
		
		
		//CUSTOMER'S MONEY CHANGE
		double finalChange = (cashMoney - totalWithTax);
		
		//OUTPUT
		System.out.println(">> THE CUSTOMER'S MONEY CHANGE <<");
		System.out.printf("Total price after adding 10%% tax : IDR%.2f\n", finalChange);

	}

}
