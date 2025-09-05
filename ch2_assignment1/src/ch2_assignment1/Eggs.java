package ch2_assignment1;

import java.util.Scanner;

public class Eggs {

	public static void main(String[] args) {
		final double dozen_price = 3.25;
		final double loose_egg_price = 0.45;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the number of eggs to order: ");
		
		int totalEggs = scanner.nextInt();
		
		int dozens = totalEggs / 12;
		int looseEggs = totalEggs % 12;
		
		double totalCost = (dozens * dozen_price) + (looseEggs * loose_egg_price);
		
		System.out.println("You ordered " + totalEggs + " eggs. That's " + dozens + " at $" + dozen_price + " per dozen and " + looseEggs + " loose eggs at " + loose_egg_price + " cents each for a total of $" + totalCost);

	}

}
