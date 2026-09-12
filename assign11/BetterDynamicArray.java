package assign11;

/**
 * This class represents a generic better dynamic array, doubling the length of
 * the backing array when more space is needed and never shrinking. Because it's
 * generic, it can be used with any object type, including AudioEvent and
 * TrackEvent
 *
 * Within this class `T` is whatever type of object this particular dynamic
 * array is storing. You can treat it like any other class type, for the most
 * part
 * 
 * @author Prof. Parker, Prof. Heisler, Prof. Jones and Roanan Hammons
 * @version 2025-3-11
 */
public class BetterDynamicArray<T> {

	private T[] elements; // the backing array
	private int elementCount; // the number of elements

	/**
	 * Creates a dynamic array with space for ten elements, but zero spaces
	 * occupied.
	 * 
	 * DO NOT MODIFY THIS METHOD
	 */
	public BetterDynamicArray() {
		// use this method anywhere you need to create a new backing array
		elements = createBasicArray(10);
		elementCount = 0;
	}

	/**
	 * Appends the given element to end of this dynamic array.
	 * 
	 * @param value - the element to append
	 */
	public void add(T value) {
		insert(elementCount, value);
	}

	/**
	 * Inserts a given element into this dynamic array at a given index.
	 * 
	 * @param index - the index at which to insert
	 * @param value - the element to insert
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	public void insert(int index, T value) {
		if (index < 0 || index > elementCount) {
			throw new IndexOutOfBoundsException(
					"Index " + index + "is invalid for adding to this array with length " + elementCount);
		}

		if (elementCount == elements.length)
			doubleBackingArray();

		for (int i = elementCount; i > index; i--) {
			elements[i] = elements[i - 1];
		}

		elements[index] = value;

		elementCount++;

	}

	/**
	 * Creates a new array with twice the length as the backing array. Copies all
	 * elements from the backing array to the new array. Sets the backing array
	 * reference to the new array.
	 */
	private void doubleBackingArray() {
		T[] largerArray = createBasicArray(elements.length * 2);
		for (int i = 0; i < elements.length; i++)
			largerArray[i] = elements[i];
		elements = largerArray;
	}

	/**
	 * Gets the element stored in this dynamic array at the given index.
	 * 
	 * @param index - the index of the element to get
	 * @return the element at the given index
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	public T get(int index) {
		if (index < 0 || index >= elementCount) {
			throw new IndexOutOfBoundsException(
					"Index " + index + "is invalid for adding to this array with length " + elementCount);
		}

		return elements[index];
	}

	/**
	 * Returns the number of elements in this dynamic array.
	 * 
	 * @return the number of elements
	 */
	public int size() {
		return elementCount;
	}

	/**
	 * Sets (i.e., changes) the element stored in this dynamic array at the given
	 * index to the given integer.
	 * 
	 * @param index - the index of the element to set
	 * @param value - the new element value for setting the element
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	public void set(int index, T value) {
		if (index < 0 || index >= elementCount) {
			throw new IndexOutOfBoundsException(
					"Index " + index + "is invalid for adding to this array with length " + elementCount);
		}

		elements[index] = value;
	}

	/**
	 * Removes the element at the given index from this dynamic array.
	 * 
	 * @param index - the index of the element to delete
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	public void remove(int index) {

		if (index < 0 || index >= elementCount) {
			throw new IndexOutOfBoundsException(
					"Index " + index + "is invalid for adding to this array with length " + elementCount);
		}

		for (int i = index; i < elementCount; i++) {
			elements[i] = elements[i + 1];
		}

		elementCount--;

	}

	/**
	 * Removes the first element in the array that is equal to the given value. If
	 * no equal element is found, the array is not changed.
	 * 
	 * @param value - the element to be removed
	 */
	public void remove(T value) {

		int index = -1;

		for (int i = 0; i < elementCount; i++) {
			if (elements[i] == value) {
				index = i;
			}
		}

		if (index > -1) {
			remove(index);
		}

	}

	/**
	 * Removes all elements from the dynamic array.
	 */
	public void clear() {
		elementCount = 0;

	}

	/**
	 * Generates a textual representation of this dynamic array.
	 * 
	 * @return the textual representation
	 * 
	 */
	public String toString() {
		String result = "[";
		if (size() > 0)
			result += get(0);

		for (int i = 1; i < size(); i++)
			result += ", " + get(i);

		return result + "] backing array length: " + elements.length;
	}

	/**
	 * Create an array of T with the given size (sort of) This method is included
	 * because of a deficiency in Java's generics implementation Conceptually, this
	 * is just doing `return new T[arraySize]` but there's some subtleties that you
	 * don't need to worry about
	 *
	 * @param arraySize how big of an array to return
	 * @return an array of T's of the given size
	 */
	private T[] createBasicArray(int arraySize) {
		return (T[]) (new Object[arraySize]);
	}
}