package Tugas;

public class Dice {
	
	public static void dicesubstraction(int[][] dicesum, int[][]dicemultiplication) {
	int j, k;
	for (j = 0; j < 6; j ++) {
		for (k = 0; k < 6; k ++) {
			int result = dicemultiplication[j][k] - dicesum[j][k];
			System.out.println("Dice subs[" + (j+1) + "][" + (k+1) + "] = " + 
			dicemultiplication[j][k] + " - " + dicesum[j][k] + " = " + result);
			
			}
		}
	}
	
	public static void main(String[] args) {
		
		int dicesum[][] = new int [6][6];
		int dicemultiplication[][] = new int[6][6];

		int j, k;
		
		System.out.println("Dice Sum");
		for (j = 0; j < 6; j ++) {
			for (k = 0; k < 6; k ++) {
				dicesum[j][k] = (j+1) + (k+1);
				System.out.println("Dice[" + (j+1) + "][" + (k+1) + "] = " + dicesum[j][k]);
			}
		}
		
		System.out.println("Dice Multiplication");
		for (j = 0; j < 6; j ++) {
			for (k = 0; k < 6; k ++) {
				dicemultiplication[j][k] = (j+1) * (k+1);
				System.out.println("Dice[" + (j+1) + "][" + (k+1) + "] = " + dicemultiplication[j][k]);
			}
		}

		System.out.println("Dice Substraction");
		dicesubstraction(dicesum, dicemultiplication);
		
		
	}

}
