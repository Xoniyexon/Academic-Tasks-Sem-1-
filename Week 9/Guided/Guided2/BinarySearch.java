package Guided2;

import java.util.Scanner;
import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Meminta jumlah nama yang akan diinputkan
		System.out.println("How many name do you want to input?: ");
		int numberOfNames = sc.nextInt();

		// Mengosongkan buffer scanner
		sc.nextLine();

		// Menginisialisasi array names
		String[] names = new String[numberOfNames];

		// Menginput nama-nama
		for (int i = 0; i < numberOfNames; i++) {
			System.out.print("Input name " + (i + 1) + ": ");
			names[i] = sc.nextLine();
		}

		// Mengurutkan array names
		Arrays.sort(names);

		// Menampilkan daftar nama yang telah diurutkan
		System.out.println("Sorted names: ");
		for (int i = 0; i < numberOfNames; i++) {
			System.out.println((i + 1) + ". " + names[i]);
		}

		// Meminta nama yang ingin dicari
		System.out.println("Which name do you want to search?: ");
		String nameToSearch = sc.nextLine();

		// Mencari nama dengan linear search
		int index = binarySearch(names, nameToSearch);

		// Menampilkan hasil pencarian
		if (index != -1) {
			System.out.println("Name found at index " + index);
		} else {
			System.out.println("Name not found");
		}

		// Menutup scanner
		sc.close();

	}

	private static int binarySearch(String[] names, String targetName) {
		int left = 0;
		int right = names.length - 1;

		while (left <= right) {
			int mid = left + (right - left) / 2;
			int comparison = names[mid].compareToIgnoreCase(targetName);

			if (comparison == 0) {
				return mid;
			}
			if (comparison < 0) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return -1;
	}

}
