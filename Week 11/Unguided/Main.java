package Tugas;

public class Main {
	public static void main(String[] args) {
		// Create Penguin
		Penguin[] penguins = createPenguins();

		// print before add and delete
		printPenguins(penguins);

		// add penguin
		Penguin newPenguin = new Penguin("Peach", "Macaroni", 3, 11.4);
		penguins = addPenguin(penguins, newPenguin);

		// delete penguin
		penguins = deletePenguin(penguins, "paul");


		// print after add and delete
		printPenguins(penguins);
	}

	public static Penguin[] createPenguins() {
		Penguin[] penguins = new Penguin[6];

		penguins[0] = new Penguin("Penny", "Emperor", 3, 15.5);
		penguins[1] = new Penguin("Peter", "King", 2, 12.3);
		penguins[2] = new Penguin("Paul", "Adelie", 4, 10.8);
		penguins[3] = new Penguin("Polly", "Chinstrap", 1, 8.2);
		penguins[4] = new Penguin("Piper", "Gentoo", 5, 13.6);

		return penguins;
	}

	public static void printPenguins(Penguin[] penguins) {
		for (int i = 0; i < penguins.length; i++) {
			if (penguins[i] != null) {
				penguins[i].printPenguin();
				System.out.println();
			}
		}
	}

	public static Penguin[] addPenguin(Penguin[] penguins, Penguin newPenguin) {
		for (int i = 0; i < penguins.length; i++) {
			if (penguins[i] == null) {
				penguins[i] = newPenguin;
				System.out.println(newPenguin.name + " has been added.");
				return penguins;
			}
		}

		System.out.println("No more penguins can be added.");
		return penguins;
	}

	public static Penguin[] deletePenguin(Penguin[] penguins, String name) {
		for (int i = 0; i < penguins.length; i++) {
			if (penguins[i] != null && penguins[i].name.equalsIgnoreCase(name)) {
				penguins[i] = null;
			System.out.println(name + " has been deleted.");
			return penguins;
			}
		}	
		System.out.println("Penguin with name " + name + " not found.");
		return penguins;
	}

}
