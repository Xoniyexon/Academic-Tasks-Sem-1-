package Tugas;

import java.util.Scanner;

public class LanjutanKodeGuided {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int mainChoice;
		int subChoice;

		do {
			// Main Menu
			System.out.println("Main Menu:");
			System.out.println("1. Calculate Area");
			System.out.println("2. Calculate Volume");
			System.out.println("0. Exit");
			System.out.println("Enter your choice: ");
			mainChoice = scanner.nextInt();

			switch (mainChoice) {
			case 1: // 1 = Calculate area
				do {
					System.out.println("Area Calculation:");
					System.out.println("1. Rectangle");
					System.out.println("2. Square");
					System.out.println("3. Circle");
					System.out.println("0. Go Back");
					System.out.println("Enter your choice: ");
					subChoice = scanner.nextInt();

					switch (subChoice) {
					case 1: // 1 = Rectangle
						System.out.println("Enter the length of the rectangle: ");
						double length = scanner.nextDouble();
						System.out.println("Enter the width of the rectangle: ");
						double width = scanner.nextDouble();
						double rectangleArea = (length * width);
						System.out.printf("The area of the rectangle is: %.2f\n", rectangleArea);
						break;

					case 2: // 2 = Square
						System.out.println("Enter the side of the square: ");
						double side = scanner.nextDouble();
						double squareArea = (side * side);
						System.out.printf("The area of the square is: %.2f\n", squareArea);
						break;

					case 3: // 3 = Circle
						System.out.println("Enter the radius of the circle: ");
						double radius = scanner.nextDouble();
						double circleArea = (radius * radius * Math.PI);
						System.out.printf("The area of the circle is: %.2f\n", circleArea);
						break;

					case 0:
						System.out.println("Returning to the main menu.");
						break;

					default:
						System.out.println("Invalid choice. Please try again.");
					}
				} while (subChoice != 0);
				break;

			case 2: // Calculate Volume
				do {
					System.out.println("Volume Calculation");
					System.out.println("1. Cube");
					System.out.println("2. Cuboid");
					System.out.println("3. Sphere");
					System.out.println("0. Go Back");
					System.out.println("Enter your choice: ");
					subChoice = scanner.nextInt();

					switch (subChoice) {
					case 1: // Cube
						System.out.println("Enter the side of the cube: ");
						double side = scanner.nextDouble();
						double cubeVolume = (side * side * side);
						System.out.printf("The volume of the cube is: %.2f\n", cubeVolume);
						break;

					case 2: // Cuboid
						System.out.println("Enter the length of the cuboid: ");
						double length = scanner.nextDouble();
						System.out.println("Enter the width of the cuboid: ");
						double width = scanner.nextDouble();
						System.out.println("Enter the height of the cuboid: ");
						double height = scanner.nextDouble();
						double cuboidVolume = (length * width * height);
						System.out.printf("The volume of the cuboid is: %.2f\n", cuboidVolume);
						break;

					case 3: // Sphere
						System.out.println("Enter the radius of the sphere: ");
						double radius = scanner.nextDouble();
						double sphereVolume = (radius * radius * radius * Math.PI * (4.0 / 3.0));
						System.out.printf("The volume of the sphere is: %.2f\n", sphereVolume);
						break;

					case 0:
						System.out.println("Returning to the main menu.");
						break;

					default:
						System.out.println("Invalid choice. Please try again.");
					}
				} while (subChoice != 0);
				break;

			case 0:
				System.out.println("Exiting the program.");
				break;

			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (mainChoice != 0);
		scanner.close();

	}

}
