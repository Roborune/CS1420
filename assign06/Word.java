package assign06;

public class Word {

	private char[] letters;

	public Word(String word) {
		letters = new char[word.length()];
		for (int i = 0; i < word.length(); i++) {
			char letter = word.charAt(i);
			if (letter < 65 || letter > 122 || (letter > 90 && letter < 97)) {
				throw new IllegalArgumentException();
			}
			letters[i] = letter;
		}
	}

	/**
	 * calls the isPalindrome instance method
	 * 
	 * @return the method isPalindrome
	 */
	public boolean isPalindrome() {
		return isPalindrome(0, letters.length);
//		String backwards = "";
//		String normal = "";
//		for (int i = 0; i < letters.length; i++) {
//			backwards += letters[letters.length - i -1];
//			normal += letters[i];
//		}
//
//		if (backwards.equals(normal)) {
//			return true;
//		}
//		return false; 

//		I was too tired to do this right so I made this, don't want to remove it though.

	}

	/**
	 * by incrementing t-words the center of the array and checking each char on the
	 * new min / max determines if array is a palindrome
	 * 
	 * @param startIndex typically just a 0 but the start of the array, increments
	 *                   up
	 * @param endIndex   typically the end of the array, increments down
	 * @return true or false depending if array is a palindrome
	 */
	private boolean isPalindrome(int startIndex, int endIndex) {
		if (startIndex == letters.length)
			return true;
		if (endIndex >= startIndex) {
			return true;
		}

		if (letters[startIndex] == (letters[endIndex])) {
			return isPalindrome(startIndex + 1, endIndex - 1);
		}

		return false;

	}

	/**
	 * calls replaceLetter instance method and with what it returns returns a new
	 * Word object itself
	 * 
	 * @param letter      letter variable for method
	 * @param replacement replacement variable for method
	 * @return the replaceLetter instance method
	 */
	public Word replaceLetter(char letter, char replacement) {

		return new Word(replaceLetter(letter, replacement, 0, ""));
	}

	/**
	 * given letters array and two variables determining what letter to replace and
	 * what to replace it with creates a string to return
	 * 
	 * @param letter      letter to check for in the array
	 * @param replacement the letter to replace all letters the previous variable
	 *                    checks for
	 * @param startIndex  typically 0, where to start in the array
	 * @param newWord     a empty string to add on to get the string to return
	 * @return returns a string from the array replacing all "letter" variable chars
	 *         with "replacement" variable char
	 */
	private String replaceLetter(char letter, char replacement, int startIndex, String newWord) { // Had to add another
																									// parameter because
																									// I CANNOT figure
																									// this out.
		// base
		if ((replacement < 65 || replacement > 122 || (replacement > 90 && replacement < 97))
				|| (letter < 65 || letter > 122 || (letter > 90 && letter < 97))) {
			throw new IllegalArgumentException();
		}

		if (startIndex == letters.length) {
			return newWord;
		}

		if (letters[startIndex] == letter) {
			newWord += replacement;
		} else {
			newWord += letters[startIndex];
		}

		return replaceLetter(letter, replacement, startIndex + 1, newWord);

	}

	/**
	 * A driver that takes the Object and inverts all the values within
	 */
	public void reverse() {
		reverse(0, letters.length - 1);
	}

	/**
	 * given an letters array reverses all chars held within
	 * 
	 * @param startIndex where to begin the reversal process
	 * @param endIndex   where to end the reversal process
	 */
	private void reverse(int startIndex, int endIndex) {
		char temp;
		if (startIndex < endIndex) {
			temp = letters[startIndex];
			letters[startIndex] = letters[endIndex];
			letters[endIndex] = temp;
			reverse(startIndex + 1, endIndex - 1);
		}
	}

	/**
	 * Generates and returns a String object to represent this Word object (driver
	 * method).
	 * 
	 * @return a String object that represents this Word object
	 */
	public String toString() {
		return toString(0);
	}

	/**
	 * Generates and returns a String object to represent the letters of this Word
	 * object from a given index to the last index (recursive method).
	 * 
	 * @param startIndex - index at which to start
	 * @return the letters of this Word from startIndex to the last index, as a
	 *         String
	 */
	private String toString(int startIndex) {
		// base case
		if (startIndex == letters.length)
			return "";
		// recursive case
		return letters[startIndex] + toString(startIndex + 1);
	}
}
