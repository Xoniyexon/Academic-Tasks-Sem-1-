package Quiz;

public class ChickenSort {
	public static void sortByWeightDescending(Chicken[] chickens) {
		int n = chickens.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (chickens[j] != null && chickens[j + 1] != null) {
					if (chickens[j].weightKg < chickens[j + 1].weightKg) {
						Chicken temp = chickens[j];
						chickens[j] = chickens[j + 1];
						chickens[j + 1] = temp;
					}
				} else if (chickens[j] == null && chickens[j + 1] != null) {
					Chicken temp = chickens[j];
					chickens[j] = chickens[j + 1];
					chickens[j + 1] = temp;
				}
			}
		}
	}
	
	public static void sortByIdAscending(Chicken[] chickens) {
		int n = chickens.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (chickens[j] != null && chickens[j + 1] != null) {
					if (chickens[j].id > chickens[j + 1].id) {
						Chicken temp = chickens[j];
						chickens[j] = chickens[j + 1];
						chickens[j + 1] = temp;
					}
				} else if (chickens[j] == null && chickens[j + 1] != null) {
					Chicken temp = chickens[j];
					chickens[j] = chickens[j + 1];
					chickens[j + 1] = temp;
				}
			}
		}
	}
}
