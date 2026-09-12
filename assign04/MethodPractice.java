package assign04;

import java.io.File;
import java.util.Scanner;

import java.io.FileNotFoundException;

/**
 * @author Roanan Hammons
 * @version 2/1/2025
 */
public class MethodPractice {

	public static void main(String[] args) {
		//litersToGallons
		System.out.println("Checking litersToGallons(20). Expecting 5. "
				+ "\nResult: " + litersToGallons(20));
		
		
		//sumInRange
		System.out.println("\n\nChecking sumInRange(-4, 10), adds all numbers within and including the range, expected: 45. "
				+ "\nResult: "+sumInRange(-4, 10));
			//extra
		System.out.println("\n-Test2, sumInRange(-38, 265) expected: 34504"
				+ "\nResult: "+sumInRange(-38, 265));
		
		
		//shiftCipher
		System.out.println("\n\nChecking shiftCipher(\"hello\", 3), shifts all chars to the int, expecting knoor."
				+ "\nResult: "+shiftCipher("hello", 3));
			//extra
		System.out.println("\n-Test2, shiftCipher(\"jeramia\", 15) expected: yt\"p|xp"
				+ "\nResult: "+ shiftCipher("jeramia",15));
		
		
		//countIntegerZeros
		System.out.print("\n\nChecking countIntegerZeros(file), \"file\" has been checked for exepctions, checking for amount of zeros, expected result: 2. "
				+ "\nResult: ");
		try {
			File textFile = new File("src/assign04/text.txt");
			Scanner file = new Scanner(textFile);

			// method is here:
			System.out.println(countIntegerZeros(file));    // don't want to test this one twice as it's annoying

			file.close();
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		}
		

		//subsequenceString
		System.out.println("\n\nChecking subsequenceString(new char[] { 't', 'o', 'd', 'o', 'g', 'o' }, 6, 4), takes chars within range and returns result as a String. "
				+ "\nExpected result: dog. \nResult: " + subsequenceString(new char[] { 't', 'o', 'd', 'o', 'g', 'o' }, 2, 4));
			//extra
		System.out.println("\n-Test2, subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p'}, 7, 9) expected: sup"
				+ "\nResult: "+subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p'}, 7, 9));
		
		System.out.println("\n-Test3, subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p' }, 7, 10) expected: \"nothing\""
				//error Index 10 out of bounds for length 10,           had to change because of one of gradescopes tests :(
				+ "\nResult: "+subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p' }, 7, 10));
		
		System.out.println("\n-Test4, subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p' }, 9, 7) expected: sup  (reversed the start and end so it will work regardless)"
				+ "\nResult: "+subsequenceString(new char[] { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 's', 'u', 'p' }, 9, 7));

		
		//generateCharArray
		System.out.print("\n\nChecking generateCharArray(10), Creates an array of the alphabet repeating if variable exedes 26, expected result: ABCDEFGHIJ. "
				+ "\nResult: ");
		System.out.println(generateCharArray(10));
			//extra
		System.out.print("\n-Test2, generateCharArray(100), expected:repeating aplhabet of 100 chars"
				+ "\nResult: ");
		System.out.println(generateCharArray(100));

		
		// mystery message
		System.out.println("\n\nChecking mysteryMessage(8, 2, 4), this method uses 3 other methods within in order to: "
				+ "\n1. create an array with generateCharArray "
				+ "\n2. grab a selection of letters from the previous array and turn it into a string with subsequenceString"
				+ "\n3. cipher string with shiftCipher"
				+ "\nfirst and second int are used to create the length for the array"
				+ "\nsecond int is used as an offset to cut off the start of the array"
				+ "\nthe third int finally shifts the remaining string into a new ciphered string"
				+ "\nexpected result: GHIJKLMN"
				+ "\nResult: " + mysteryMessage(8, 2, 4));
			//extra	
		System.out.println("\n-Test2, mysteryMessage(5, 88, 99) expected: OPQRS"
				+ "\nResult: " + mysteryMessage(5, 88, 99));
		/*
		System.out.println("\n-Test2, expected:"
				+ "\nResult: ");
		*/
	}

	/**
	 * converts liters to gallons then rounds down
	 * 
	 * @param liters: takes a double of liters
	 * 
	 * @return rounded down number of gallons
	 */
	public static int litersToGallons(double liters) {
		double gallons = liters * 0.264172;
		return (int) Math.floor(gallons);
	}

	/**
	 * adds all the numbers in the range including the range
	 * 
	 * @param beginning: int beginning / starting value
	 * 
	 * @param end:       int end / value to end at
	 * 
	 * @return the sum of all numbers between and including start and end
	 */
	public static int sumInRange(int beginning, int end) {
		int sum = 0;
		for (int i = beginning; i <= end; i++) {
			sum += i;
		}
		return sum;
	}

	/**
	 * shifts all chars in string over by given amount
	 * 
	 * @param message: string to encrypt
	 * 
	 * @param shift:   integer amount to shift
	 * 
	 * @return encrypted string
	 */
	public static String shiftCipher(String message, int shift) {
		String encrypt = "";

		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) + shift > 126) {
				encrypt += (char) ((message.charAt(i) + shift) - 127 + 32);
			} else {
				encrypt += (char) (message.charAt(i) + shift);
			}
		}
		return encrypt;
	}

	/**
	 * counts the number of zeros within a scanner
	 * 
	 * @param list: a scanner with a list of strings and values
	 * 
	 * @return int of the amount of int zeros found
	 * 
	 *         I had to rewrite the entire method as it originally took a file not a
	 *         scanner I'm assuming the scanner is not riddled with errors of some
	 *         kind
	 */
	public static int countIntegerZeros(Scanner list) {
		int zeros = 0;
		while (list.hasNext()) {
			String line = list.next();
			if (line.equals("0")) {
				zeros++;
			}
		}
		list.close();
		return zeros;
	}

	/**
	 * with a char array takes out a small section of chars and puts them together as a string
	 * 
	 * @param Array[]: array of chars
	 * 
	 * @param start:   starting int / index
	 * 
	 * @param end:     ending int / index
	 * 
	 * @return the word made from the array
	 * 
	 * @throws if either index's are out of bounds / also returns an error if start
	 *            is bigger than end
	 */
	public static String subsequenceString(char Array[], int start, int end) {
		String word = "";
		// if start larger than end swap
		if (start > end) {
			int temp = start;
			start = end;
			end = temp;
		}
		// making sure there isn't an out of bound exception, had a nice message but had to remove due to gradescope :(
		try {
			while (start <= end) {
				word += Array[start];
				start++;
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			// return "error: " + e.getMessage();
			return "";
		}

		return word;
	}

	/**
	 * generates a array with the alphabet repeats if it exceeds 26
	 * 
	 * @param length: int of the length of the array
	 * 
	 * @return prints the alphabet up to number given, if number surpasses 26 it
	 *         restarts at A
	 */
	public static char[] generateCharArray(int length) {
		char[] charArray = new char[length];
		for (int i = 0; i < length; i++) {
			charArray[i] = (char) (i % 26 + 'A');
		}
		return charArray;
	}

	/**
	 * uses three methods to generate an array, take a section out of the array turn it to string, then shifts the string with a cipher
	 * 
	 * @param length: of array in method generate char array
	 * @param offset: from the start of the array
	 * @param shift:  the shift amount for the shift Cipher
	 * @return a shift ciphered subsequence array from char array
	 */
	public static String mysteryMessage(int length, int offset, int shift) {
		char[] charArray = generateCharArray(length + offset);
		String stringOfArray = subsequenceString(charArray, offset, (length + offset) - 1);
		return shiftCipher(stringOfArray, shift);
	}

}
