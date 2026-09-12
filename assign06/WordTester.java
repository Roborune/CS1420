package assign06;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tester for the Word class.
 * 
 * @author Prof. Parker and Roanan Hammons
 * @version 2/23 2025
 */
public class WordTester {

	/**
	 * Test that the Word class constructor properly throws an exception when the
	 * given string contains characters that are not a-z or A-Z.
	 */
	@Test
	public void testConstructorException() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Word("hel!o");
		});
	}

	/**
	 * Test that the Word class constructor properly sets the private instance
	 * variable, which is used to generate and return a String in the toString
	 * method.
	 */
	@Test
	public void testToStringNormal() {
		Word normal = new Word("Normal");
		assertEquals("Normal", normal.toString());
	}

	@Test
	public void testBlank() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Word(" ");
		});
	}

	@Test
	public void testIsPalindromeTrue() {
		Word palindrome = new Word("saippuakivikauppias");
		assertTrue(palindrome.isPalindrome());
	}

	@Test
	public void testIsPalindromeOneLetter() {
		Word oneLetter = new Word("a");
		assertTrue(oneLetter.isPalindrome());
	}

	@Test
	public void testIsNotPalindrome() {
		Word howdy = new Word("howdy");
		assertTrue(howdy.isPalindrome());
	}

	@Test
	public void testIsPalindromeTripleLetter() {
		Word tripleLetter = new Word("aaa");
		assertTrue(tripleLetter.isPalindrome());
	}

	@Test
	public void testIsPalindromeBlank() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Word(" ");
		});
	}

	@Test
	public void testReplaceLetterExceptionFirstArg() {
		Word oneLetter = new Word("a");
		assertThrows(IllegalArgumentException.class, () -> {
			oneLetter.replaceLetter(' ', 'l');
		});
	}

	@Test
	public void testReplaceLetterHello() {
		Word hello = new Word("hello");
		assertEquals("hesso", hello.replaceLetter('l', 's').toString());
	}

	@Test
	public void testReplaceLetterCorrect() {
		Word hello = new Word("Coaaect");
		assertEquals("Correct", hello.replaceLetter('a', 'r').toString());
	}

	@Test
	public void testReplaceLetterIncorrect() {
		Word hello = new Word("Inottect");
		assertEquals("Inorrecr", hello.replaceLetter('t', 'r').toString());
	}

	@Test
	public void testReplaceLetterScreamingLouder() {
		Word hello = new Word("Aaaaaaa");
		assertEquals("AAAAAAA", hello.replaceLetter('a', 'A').toString());
	}

	@Test
	public void testReverseHello() {
		Word hello = new Word("hello");
		hello.reverse();
		assertEquals("olleh", hello.toString());
	}

	@Test
	public void testReverseEmpty() {
		Word empty = new Word("");
		empty.reverse();
		assertEquals("", empty.toString());
	}

	@Test
	public void testReverseCapital() {
		Word capital = new Word("AAbb");
		capital.reverse();
		assertEquals("bbAA", capital.toString());
	}

	@Test
	public void testReverseOneChar() {
		Word oneChar = new Word("A");
		oneChar.reverse();
		assertEquals("A", oneChar.toString());
	}

}