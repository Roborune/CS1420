//CS 1420-001, Assignment 1 by Roanan Hammons(January 12, 2025)
package assign01;

public class DistanceCalculator {

	public static void main(String[] args) {
		// My UID number
		int uid = 1563524;
		// this is in "inches"
		// Math:
		// There are 5280 feet in 1 mile.
		// There are 12 inches in 1 foot.
		// 63360 inches in a mile

		int miles = uid / 63360;
		int feet = ((uid - (miles * 63360)) / 12);
		int inches = ((uid - (miles * 63360)) - feet * 12);
		// Goal:
		// 171400 inches is equivalent to 2 miles, 3723 feet, and 4 inches.
		System.out.println(
				uid + " inches is equivalent to " + miles + " miles, " + feet + " feet, and " + inches + " inches.");

	}

}
