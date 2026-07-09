package ABC;


import java.util.Scanner;

public class testestes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner (System.in);
		
		System.out.print("Input lenght (in meters) :");
		Double meters = scanner.nextDouble();
		
		Double meterstofeet = 3.281; // 1 meters = 3.28084
		Double meterstomiles = 0.00062137; // 1 meters = 0.000621371

		
		System.out.printf("\nIn Feet = %.4f ft", (meters*meterstofeet));
		System.out.printf("\nIn Miles = %.4f %s", (meters*meterstomiles), "miles");
	}

}
