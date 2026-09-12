package assign05;

/**
 * This class uses objects of the Rectangle and Circle classes. It uses several
 * methods from each class to confirm that they are working correctly.
 * 
 * @author Prof. Heisler and Roanan Hammons
 * @version 2025-2-15
 */
public class ShapesDemo {
	/**
	 * The main method simply calls the demo methods for each part.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		demoPartOne();

		demoPartTwo();
	}

	/**
	 * This method works with only the Rectangle class for assignment part 1.
	 */
	public static void demoPartOne() {
		// Create some Rectangle objects
		Rectangle r1 = new Rectangle();
		Rectangle r2 = new Rectangle(5, 7, 10, 20);

		Rectangle r3 = new Rectangle(-10, 8, 5, 15);
		Rectangle r4 = new Rectangle(1, 1, 2, 2);

		// getX
		checkResult("getX", "5", "" + r2.getX());
		checkResult("getX", "-10", "" + r3.getX()); // my addition

		// getY
		checkResult("getY", "7", "" + r2.getY());
		checkResult("getY", "8", "" + r3.getY()); // my addition

		// getWidth
		checkResult("getWidth", "10", "" + r2.getWidth());
		checkResult("getWidth", "5", "" + r3.getWidth()); // my addition

		// getHeight
		checkResult("getHeight", "20", "" + r2.getHeight());
		checkResult("getHeight", "2", "" + r4.getHeight()); // my addition

		// move
		r1.move(4, 12);
		checkResult("move x", "4", "" + r1.getX());
		checkResult("move y", "12", "" + r1.getY());

		r4.move(10, -10);
		checkResult("move x", "10", "" + r4.getX());
		checkResult("move y", "-10", "" + r4.getY());// my addition

		// scale
		r1.scale(11, 2);
		checkResult("scale width", "11", "" + r1.getWidth());
		checkResult("scale height", "2", "" + r1.getHeight());

		r4.scale(11, 2);
		checkResult("scale width", "22", "" + r4.getWidth());
		checkResult("scale height", "4", "" + r4.getHeight());// my addition

		// largerThan
		checkResult("largerThan", "false", "" + r1.largerThan(r2));
		checkResult("largerThan", "false", "" + r3.largerThan(r4)); // the scaling test kinda fricks with this

		// toString
		checkResult("toString", "10 x 20 rectangle at (5, 7)", r2.toString());
		checkResult("toString", "22 x 4 rectangle at (10, -10)", r4.toString()); // my addition

		// bounding rectangle
		Rectangle boundR1R2 = r1.boundingRectangle(r2);
		checkResult("boundingRectangle", "11 x 20 rectangle at (4, 7)", "" + boundR1R2);

		Rectangle boundR3R4 = r3.boundingRectangle(r4);
		checkResult("boundingRectangle", "42 x 33 rectangle at (-10, -10)", "" + boundR3R4);// my addition
	}

	/**
	 * This method works with both classes for assignment part 2.
	 */
	public static void demoPartTwo() {
		// Create some Circle objects
		Circle c1 = new Circle();
		Circle c2 = new Circle(4, 5, 6);

		Circle c3 = new Circle(0, 0, 10);
		Circle c4 = new Circle(88, 88, 2);

		// getX
		checkResult("getX", "4", "" + c2.getX());
		checkResult("getX", "0", "" + c3.getX());// my addition

		// getY
		checkResult("getY", "5", "" + c2.getY());
		checkResult("getY", "88", "" + c4.getY());// my addition

		// getRadius
		checkResult("getRadius", "6", "" + c2.getRadius());
		checkResult("getRadius", "10", "" + c3.getRadius());// my addition

		// move
		c1.move(-2, -3);
		checkResult("move x", "-2", "" + c1.getX());
		checkResult("move y", "-3", "" + c1.getY());// my addition

		c3.move(-100, -100);
		checkResult("move x", "-100", "" + c3.getX());
		checkResult("move y", "-100", "" + c3.getY());// my addition

		// scale
		c1.scale(10);
		checkResult("scale", "10", "" + c1.getRadius());

		c4.scale(100);
		checkResult("scale", "200", "" + c4.getRadius());// my addition

		// largerThan
		checkResult("largerThan", "true", "" + c1.largerThan(c2));
		checkResult("largerThan", "false", "" + c3.largerThan(c4));// my addition

		// toString
		checkResult("toString", "r = 6 circle at (4, 5)", c2.toString());
		checkResult("toString", "r = 200 circle at (88, 88)", c4.toString());// my addition

		// bounding rectangle 1
		Rectangle boundC2 = c2.boundingRectangle();
		checkResult("bounding rectangle 1", "12 x 12 rectangle at (-2, -1)", "" + boundC2);

		Rectangle boundC3 = c3.boundingRectangle();
		checkResult("bounding rectangle 1", "20 x 20 rectangle at (-110, -110)", "" + boundC3); // my addition

		// bounding rectangle 2
		Rectangle boundC1C2 = c1.boundingRectangle(c2);
		checkResult("bounding rectangle 2", "22 x 24 rectangle at (-12, -13)", "" + boundC1C2);

		Rectangle boundC3C4 = c3.boundingRectangle(c4);
		checkResult("bounding rectangle 2", "400 x 400 rectangle at (-112, -112)", "" + boundC3C4);// my addition
	}

	/**
	 * A private helper method for printing out a useful message.
	 * 
	 * @param description - what is being checked
	 * @param expected    - expected output
	 * @param actual      - actual output
	 */
	private static void checkResult(String description, String expected, String actual) {
		System.out.println("Checking " + description + ":");
		System.out.println("Expected: " + expected);
		System.out.println("   Yours: " + actual);
		System.out.println();
	}
}
