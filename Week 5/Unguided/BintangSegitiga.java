package Tugas;

import java.util.Scanner;

public class BintangSegitiga {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Input the triangle height: ");
		int triangleHeight = scanner.nextInt();
		
		for (int i = 1; i <= triangleHeight; i++){
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			
			System.out.println();
			
		}
		
		scanner.close();
		

	}

}
