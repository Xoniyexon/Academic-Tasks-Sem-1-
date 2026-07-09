package Quiz;

import java.util.Scanner;

public class MainChicken {

	private static int chickenCount = 5;
	private static final int MAX_CHICKENS = 6;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("AUTOMATED CHICKEN FARM MANAGEMENT SYSTEM");
		int pilihanUtama;

		Chicken[] chickens = createChickens();
		FeedingQueue feedingQueue = new FeedingQueue(MAX_CHICKENS);

		do {
			System.out.println("1. Register New Chicken");
			System.out.println("2. View All Chickens");
			System.out.println("3. Sort Chickens");
			System.out.println("4. Search Chicken by ID");
			System.out.println("5. Manage Feeding Queue");
			System.out.println("6. Exit");
			System.out.print("Your Choice: ");
			pilihanUtama = sc.nextInt();
			sc.nextLine();

			switch (pilihanUtama) {
			case 1:
				if (chickenCount >= MAX_CHICKENS) {
					System.out.println("Farm is full. Cannot register more than " + MAX_CHICKENS + " chickens.");
					break;
				}

				System.out.print("Input Chicken's Id: ");
				int newChickenId = sc.nextInt();
				sc.nextLine();

				System.out.print("Input Chicken's Name: ");
				String newChickenName = sc.nextLine();

				System.out.print("Input Chicken's Age in Days: ");
				int newChickenAge = sc.nextInt();
				sc.nextLine();

				System.out.print("Input Chicken's Weight in Kg: ");
				double newChickenWeight = sc.nextDouble();
				sc.nextLine();

				System.out.print("Input Chicken's Eggs Per Week: ");
				int newChickenEggs = sc.nextInt();
				sc.nextLine();

				Chicken chickenBaru = new Chicken(newChickenId, newChickenName, newChickenAge, newChickenWeight,
						newChickenEggs);

				chickens[chickenCount] = chickenBaru;
				chickenCount++;

				System.out.println("New Chicken has been Added. Current count: " + chickenCount);
				break;

			case 2:
				printChickens(chickens);
				break;

			case 3:
				System.out.println("1. Sort by Weight (Descending)");
				System.out.println("2. Sort by ID (Ascending)");
				System.out.print("Your Choice: ");
				int sortChoice = sc.nextInt();
				sc.nextLine();

				if (sortChoice == 1) {
					ChickenSort.sortByWeightDescending(chickens);
					System.out.println("Chickens sorted by weight (descending).");
					printChickens(chickens);
				} else if (sortChoice == 2) {
					ChickenSort.sortByIdAscending(chickens);
					System.out.println("Chickens sorted by ID (ascending).");
					printChickens(chickens);
				} else {
					System.out.println("Invalid choice.");
				}
				break;

			case 4:
				if (chickenCount == 0) {
					System.out.println("No chickens registered yet. Cannot search.");
					break;
				}

				if (!ChickenSearch.isSortedById(chickens)) {
					System.out.println("Array is not sorted by ID. Sorting now...");
					ChickenSort.sortByIdAscending(chickens);
					System.out.println("Array has been sorted by ID.");
				} else {
					System.out.println("Array is already sorted by ID.");
				}

				System.out.print("\nInput Chicken ID to search: ");
				int searchId = sc.nextInt();
				sc.nextLine();

				int foundIndex = ChickenSearch.binarySearchById(chickens, searchId);

				if (foundIndex != -1) {
					System.out.println("\n Chicken Found!");
					System.out.println("Found at index: " + foundIndex);
					System.out.println("Details:");
					chickens[foundIndex].printChicken();
				} else {
					System.out.println("\n Chicken with ID " + searchId + " not found.");
				}
				break;

			case 5:
				int queueChoice;
				do {
					System.out.println("\n--- Manage Feeding Queue ---");
					System.out.println("1. Add Chicken ID to queue (Enqueue)");
					System.out.println("2. Feed Next Chicken (Dequeue)");
					System.out.println("3. View Feeding Queue");
					System.out.println("4. Back to Main Menu");
					System.out.print("Your Choice: ");
					queueChoice = sc.nextInt();
					sc.nextLine();

					switch (queueChoice) {
					case 1:
						System.out.print("Input Chicken ID to add to queue: ");
						int enqueueId = sc.nextInt();
						sc.nextLine();

						Chicken chicken = findChickenById(chickens, enqueueId, chickenCount);
						if (chicken == null) {
							System.out.println("Error: Chicken with ID " + enqueueId + " does not exist in the farm.");
						} else if (feedingQueue.enqueue(enqueueId)) {
							System.out.println("Chicken ID " + enqueueId + " added to the feeding queue.");
						}
						break;

					case 2:
						int fedId = feedingQueue.dequeue();
						if (fedId != -1) {
							Chicken fedChicken = findChickenById(chickens, fedId, chickenCount);
							if (fedChicken != null) {
								System.out
										.println("Now feeding Chicken: " + fedChicken.name + " (ID: " + fedId + ")");
							} else {
								System.out.println("Now feeding Chicken with ID: " + fedId
										+ " (Chicken details not found in farm records).");
							}
						}
						break;

					case 3:
						feedingQueue.viewQueue();
						break;

					case 4:
						System.out.println("Returning to main menu.");
						break;

					default:
						System.out.println("Invalid choice. Please try again.");
					}
				} while (queueChoice != 4);
				break;

			case 6:
				System.out.println("Thank You.");
				break;
			}

		} while (pilihanUtama != 6);

		sc.close();
	}

	public static Chicken[] createChickens() {
		Chicken[] chickens = new Chicken[MAX_CHICKENS];
		chickens[0] = new Chicken(001, "AAA", 100, 20, 10);
		chickens[1] = new Chicken(002, "BBB", 120, 21, 11);
		chickens[2] = new Chicken(003, "CCC", 140, 22, 12);
		chickens[3] = new Chicken(004, "DDD", 160, 23, 13);
		chickens[4] = new Chicken(005, "EEE", 180, 24, 14);
		return chickens;
	}

	public static void printChickens(Chicken[] chickens) {
		if (chickenCount == 0) {
			System.out.println("No chickens registered yet.");
			return;
		}
		System.out.println("\n--- All Registered Chickens ---");
		for (int i = 0; i < chickenCount; i++) {
			if (chickens[i] != null) {
				System.out.printf("%s %d %s", "Chicken", (i + 1), ": \n");
				chickens[i].printChicken();
				System.out.println();
			}
		}
	}

	public static Chicken findChickenById(Chicken[] chickens, int id, int count) {
		for (int i = 0; i < count; i++) {
			if (chickens[i] != null && chickens[i].id == id) {
				return chickens[i];
			}
		}
		return null;
	}

	public static boolean checkDuplicateId(Chicken[] chickens, int newId) {
		for (int i = 0; i < chickenCount; i++) {
			if (chickens[i] != null) {
				if (chickens[i].id == newId) {
					return true;
				}
			}
		}
		return false;
	}


}