package assign08;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This class contains tests for the BetterDynamicArray class.
 * 
 * @author Prof. Parker and Prof. Heisler and Prof Jones and ?
 * @version ?
 */
public class BetterDynamicArrayTester {

	// These variables can be used in each test.
	// Feel free to add more.
	private static BetterDynamicArray<AudioEvent> threeEvents;
	private static AudioEvent e1, e2, e3, e4, e5, e6;

	// A private helper for making AudioEvent objects.
	// This only uses ChangeEvent objects, but assuming your
	// AudioEvent subclasses are correct, it should work for any of them.
	private static AudioEvent makeEvent(int i) {
		return new ChangeEvent(i, 0, 0);
	}

	// This code executes before each test.
	// You can reference threeEvents in your tests without having to create it.
	@BeforeEach
	public void setup() {
		e1 = makeEvent(1);
		e2 = makeEvent(2);
		e3 = makeEvent(3);
		e4 = makeEvent(4);
		e5 = makeEvent(5);
		e6 = makeEvent(6);
		threeEvents = new BetterDynamicArray<AudioEvent>();
		threeEvents.add(e1);
		threeEvents.add(e2);
		threeEvents.add(e3);
	}

	@Test
	public void testConstructor() {
		BetterDynamicArray<AudioEvent> array = new BetterDynamicArray<AudioEvent>();
		assertEquals(0, array.size(), "Constructor did not yield a 0-sized dynamic array");
		assertEquals("[] backing array length: 10", array.toString(),
				"Constructor did not yield the correct dynamic array (via toString)");
	}

	@Test
	public void testConstructorCreatesDistinctArrays() {
		BetterDynamicArray<AudioEvent> array = new BetterDynamicArray<AudioEvent>();
		BetterDynamicArray<AudioEvent> otherArray = new BetterDynamicArray<AudioEvent>();
		otherArray.add(new ChangeEvent(4, 0, 0));
		assertEquals(0, array.size(),
				"Appending an element to one DynamicArray object changed the size of a different DynamicArray object");
	}

	@Test
	public void testAppendSimple() {
		String expected = "[" + e1 + ", " + e2 + ", " + e3 + "]" + " backing array length: 10";
		assertEquals(expected, threeEvents.toString(), "Failed adding 3 elements to empty dynamic array");
		assertEquals(3, threeEvents.size(), "Incorrect size after adding 3 elements to dynamic array");
	}

	@Test
	public void testAppendLarger() {
		// Appending >= 10 elements tests the double-length growth of a dynamic array.
		AudioEvent[] largeArray = new AudioEvent[11];
		for (int i = 0; i < largeArray.length; i++) {
			largeArray[i] = makeEvent(i);
		}
		BetterDynamicArray<AudioEvent> array = new BetterDynamicArray<AudioEvent>();
		for (AudioEvent elem : largeArray)
			array.add(elem);
		String expected = Arrays.toString(largeArray) + " backing array length: 20";
		assertEquals(expected, array.toString(), "Failed adding 11 elements to dynamic array");
		assertEquals(11, array.size(), "Incorrect size after adding 11 elements to dynamic array");
	}

	@Test
	public void testInsertFront() {
		threeEvents.insert(0, e5);
		String expected = "[" + e5 + ", " + e1 + ", " + e2 + ", " + e3 + "]" + " backing array length: 10";
		assertEquals(expected, threeEvents.toString(), "Failed inserting an element to the front");
		assertEquals(4, threeEvents.size(), "Incorrect size after inserting element to the front");
	}

	@Test
	public void testInsertMiddle() {
		threeEvents.insert(1, e6);
		String expected = "[" + e1 + ", " + e6 + ", " + e2 + ", " + e3 + "]" + " backing array length: 10";
		assertEquals(expected, threeEvents.toString(), "Failed inserting an element to the middle");
		assertEquals(4, threeEvents.size(), "Incorrect size after inserting element to the middle");
	}

	@Test
	public void testInsertEnd() {
		threeEvents.insert(3, e4);
		String expected = "[" + e1 + ", " + e2 + ", " + e3 + ", " + e4 + "]" + " backing array length: 10";
		assertEquals(expected, threeEvents.toString(), "Failed inserting an element to the end");
		assertEquals(4, threeEvents.size(), "Incorrect size after inserting element to the end");
	}

	@Test
	public void testInsertInvalidLowIndex() {
		// This assertion checks that calling insert with an index that is too low
		// throws the
		// IndexIndexOutOfBoundsException.
		assertThrows(IndexOutOfBoundsException.class, () -> {
			threeEvents.insert(-1, e4);
		}, "Failed to throw exception when inserting with too-low index");
	}

	@Test
	public void testInsertInvalidHighIndex() {
		assertThrows(IndexOutOfBoundsException.class, () -> {
			threeEvents.insert(4, e4);
		}, "Failed to throw exception when inserting with too-high index");
	}

	@Test
	public void testGetElement() {
		assertEquals(e1, threeEvents.get(0), "Failed getting element from front");
		assertEquals(e2, threeEvents.get(1), "Failed getting element from middle");
		assertEquals(e3, threeEvents.get(2), "Failed getting element from end");
	}

	@Test
	public void testGetElementSizeUnchanged() {
		threeEvents.get(0);
		threeEvents.get(1);
		threeEvents.get(2);
		assertEquals(3, threeEvents.size(), "Calling getElement changed the size of dynamic array");
	}

	@Test
	public void testGetElementInvalidLow() {
		assertThrows(IndexOutOfBoundsException.class, () -> {
			threeEvents.get(-1);
		}, "Failed to throw exception when getting element with too-low index");
	}

	@Test
	public void testGetElementInvalidHigh() {
		assertThrows(IndexOutOfBoundsException.class, () -> {
			threeEvents.get(3);
		}, "Failed to throw exception when getting element with too-high index");
	}

	@Test
	public void testDoublingIsFaster() {
		double betterDynamicArrayTime = DynamicArrayTimer.appendToBetterDynamicArray(10000);
		double regularDynamicArrayTime = DynamicArrayTimer.appendToDynamicArray(10000);
		assertTrue(betterDynamicArrayTime < regularDynamicArrayTime,
				"The time to add 10k items to a doubling dynamic array should be faster, "
						+ "but it is not with the current implementation");
	}

	////////////////////////////////////////////////////////////////////////////////////////////
	// Additional tests

	@Test
	public void testArrayAddEdge() {
		threeEvents.insert(3, e4);
		assertEquals(e4, threeEvents.get(3), "");
	}
	
	
	
	@Test
	public void testArrayRemoveEdge() {
		threeEvents.remove(2);
		assertThrows(IndexOutOfBoundsException.class, () -> {
			threeEvents.get(2);
		}, "Failed to throw exception when getting element with too-high index");
	}
	
	@Test
	public void testArraySetEdge() {
		threeEvents.set(2,e4);
		assertEquals(e4,threeEvents.get(2), "Should work as the value exists");
	}
	
	@Test
	public void testArrayClear() {
		threeEvents.clear();
		assertEquals(0,threeEvents.size(), "Size should be 0 as the array has been cleared");
	}
	
	@Test
	public void testArrayClearAdd() {
		threeEvents.clear();
		threeEvents.add(e1);
		assertEquals(e1,threeEvents.get(0), "since I'm adding to an empty array it should add with no problem");
	}
	
	
	
	
	
	

	
	

}