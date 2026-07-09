package Quiz;

public class Chicken {
	int id;
	String name;
	int ageInDays;
	double weightKg;
	int eggsPerWeek;

	public Chicken(int id, String name, int ageInDays, double weightKg, int eggsPerWeek) {
		this.id = id;
		this.name = name;
		this.ageInDays = ageInDays;
		this.weightKg = weightKg;
		this.eggsPerWeek = eggsPerWeek;
	}

	public void printChicken() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Age In Days: " + ageInDays);
		System.out.println("Weight in Kg: " + weightKg);
		System.out.println("Eggs Per Week: " + eggsPerWeek);
	}

}
