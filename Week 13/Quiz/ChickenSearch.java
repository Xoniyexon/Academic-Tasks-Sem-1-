package Quiz;

public class ChickenSearch {
	public static int binarySearchById(Chicken[] chickens, int targetId) {
		int count = 0;
		for (int i = 0; i < chickens.length; i++) {
			if (chickens[i] != null) {
				count++;
			} else {
				break;
			}
		}
		
		int low = 0;
		int high = count - 1;
		
		while (low <= high) {
			int mid = low + (high - low) / 2;
			
			if (chickens[mid].id == targetId) {
				return mid;
			} else if (chickens[mid].id < targetId) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		
		return -1;
	}
	
	public static boolean isSortedById(Chicken[] chickens) {
		for (int i = 0; i < chickens.length - 1; i++) {
			if (chickens[i] != null && chickens[i + 1] != null) {
				if (chickens[i].id > chickens[i + 1].id) {
					return false;
				}
			}
		}
		return true;
	}
}

