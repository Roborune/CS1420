package assign02;

import java.util.Scanner;

/**
 * @author Roanan Hammons
 * @version 1/16/2025
 * 
 *          side note but how do I un"error" my name
 */
public class RandomGenerator {

	public static void main(String[] args) {

		// this is here so I can close the scanner
		Scanner inputName = new Scanner(System.in);
		while (true) {

			// Name input
			System.out.println("Please input your name: ");
			String name = inputName.nextLine();

			// breaking the loop :)
			if (name.equals("exit") || name.equals("no")) {
				break;
			}

			// random value "seed"
			int randomValue = 0;
			for (int i = 0; i < name.length(); i++) {
				randomValue += name.charAt(i);
			}

			// specific math numbers, also adding luck variable
			int m = 128;
			int a = 73;
			int b = 37;
			int luck = 0;

			// Printing first 5 viable numbers
			System.out.print("Lucky numbers: ");
			for (int i = 0; i < 5; i++) {
				// Forcing number to be 100 or less
				while (randomValue > 100) {
					randomValue = (a * randomValue + b) % m;
				}

				// Printing then changing value for next number
				System.out.print(randomValue + " ");
				luck += randomValue;
				randomValue = (a * randomValue + b) % m;
			}

			// out of the loop
			if (luck % 3 == 0) {
				System.out.println("\nYou are very lucky");
			} else if (luck % 3 == 1) {
				System.out.println("\nYou are pretty lucky");
			} else {
				System.out.println("\nYou are unlucky");
			}
		}
		// told me to add this, had to move scanner outside while loop beforehand
		inputName.close();
		System.out.println("Goodbye");

	}

}
