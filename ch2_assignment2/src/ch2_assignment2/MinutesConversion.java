package ch2_assignment2;

import java.util.Scanner;

public class MinutesConversion {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the number of minutes: ");
		int minutes = scanner.nextInt();
		
		double hours = minutes / 60;
		double days = hours / 24;
		
		System.out.println(minutes + " minutes equals " + hours + " hours and " + days + " days");

	}

}
