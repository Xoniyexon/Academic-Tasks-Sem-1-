package Guided1;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Meminta Jumlah nama yang akan diinputkan
		System.out.println("How many name do you want to input? :");
		int numberOfNames = sc.nextInt();
		
		// Mengosongkan buffer scanner
		sc.nextLine();
		
		// Menginisialisasi Array Names
		String [] names = new String [numberOfNames];
		
		// Menginput nama-nama
		for (int i = 0; i < numberOfNames; i++) {
			System.out.print("Input Name " + (i+1) + ": ");
			names[i] = sc.nextLine();
		}

		// Meminta nama yang ingin dicari
		System.out.println("Which name do you want to search?: ");
		String nameToSearch = sc.nextLine();
		
		// Mencari nama dengan linear search
		int index = linearSearch(names, nameToSearch);
		
		// Menampilkan hasil pencarian
		if (index != -1) {
			System.out.println("Name found at index " + index);
		} else {
			System.out.println("Name not found");
		}
		
		// Menutup scanner
		sc.close();
	}
	
	private static int linearSearch(String[] names, String targetName) {
		for (int i = 0; i < names.length; i++) {
			if (names[i].equalsIgnoreCase(targetName)) {
				return i;
			}
		}
		return -1;
	}

}
