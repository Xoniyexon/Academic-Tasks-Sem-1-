package Tugas;

import java.util.Scanner;

public class BodyMassIndex {

	// Fungsi untuk menghitung BMI
	public static double calculateBMI(double beratBadan, double tinggiBadanM) {
		return beratBadan / (tinggiBadanM * tinggiBadanM);
	}

	// Fungsi untuk mengklasifikasi
	public static void determineClassification(String jenisKelamin, double BMI, String namaAnda) {
		if (jenisKelamin.equalsIgnoreCase("Pria")) {
			if (BMI < 17) {
				System.out.printf("Tuan %s, Anda tergolong Kurus.\n", namaAnda);
			} else if (BMI >= 17 && BMI <= 23) {
				System.out.printf("Tuan %s, Anda tergolong Normal.\n", namaAnda);
			} else if (BMI > 23 && BMI <= 27) {
				System.out.printf("Tuan %s, Anda tergolong Kegemukan.\n", namaAnda);
			} else {
				System.out.printf("Tuan %s, Anda tergolong Obesitas.\n", namaAnda);
			}
		} else if (jenisKelamin.equalsIgnoreCase("Wanita")) {
			if (BMI < 18) {
				System.out.printf("Nona %s, Anda tergolong Kurus.\n", namaAnda);
			} else if (BMI >= 18 && BMI <= 25) {
				System.out.printf("Nona %s, Anda tergolong Normal.\n", namaAnda);
			} else if (BMI > 25 && BMI <= 27) {
				System.out.printf("Nona %s, Anda tergolong Kegemukan.\n", namaAnda);
			} else {
				System.out.printf("Nona %s, Anda tergolong Obesitas.\n", namaAnda);
			}
		} else {
			System.out.println("Anda Salah Menginput Jenis Kelamin, Tolong Diulangi!");
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// Input Nama

		System.out.println("Nama Anda = ");
		String namaAnda = scanner.nextLine();

		// Input Jenis Kelamin
		System.out.println("Jenis Kelamin (Pria/Wanita)= ");
		String jenisKelamin = scanner.nextLine();

		// Input Berat Badan
		System.out.println("Berat Badan (Kg)= ");
		double beratBadan = scanner.nextDouble();

		// Input Tinggi Badan
		System.out.println("Tinggi Badan (Cm)= ");
		double tinggiBadanCM = scanner.nextDouble();

		// Konversi ke Meter
		double tinggiBadanM = tinggiBadanCM / 100;
		
		// Hitung BMI
		double BMI = calculateBMI(beratBadan, tinggiBadanM);
		
		// Klasifikasi
		determineClassification(jenisKelamin, BMI, namaAnda);
	
		scanner.close();

	}

}
