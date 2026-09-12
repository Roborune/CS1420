package assign05;

/**
 * This class creates the data for Circles, and multiple methods to do varying
 * things with them
 * 
 * @author Roanan Hammons
 * @version 2025-2-15
 */
public class Circle {
	private int x;
	private int y;
	private int radius;

	/**
	 * Given a blank Circle it has these inputs
	 */
	public Circle() {
		x = 0;
		y = 0;
		radius = 1;
	}

	/**
	 * Customizable Circle
	 * 
	 * @param x pos
	 * @param y pos
	 * @param radius
	 */
	public Circle(int x, int y, int radius) {
		this.x = x;
		this.y = y;
		this.radius = radius;
	}

	/**
	 * @return returns the x cord of the Circle
	 */
	public int getX() {
		return x;
	}

	/**
	 * @return returns the y cord of the Circle
	 */
	public int getY() {
		return y;
	}

	/**
	 * @return returns the radius value of the Circle
	 */
	public int getRadius() {
		return radius;
	}

	/**
	 * Given new coordinates moves the Circle to that point
	 * 
	 * @param newX x cord
	 * @param newY y cord
	 */
	public void move(int newX, int newY) {
		x = newX;
		y = newY;
	}

	/**
	 * scales the Circle with given the factor, scale rounds to an int
	 * 
	 * @param factor scaling factor for radius
	 */
	public void scale(double factor) {
		radius = (int) (radius * factor);
	}

	/**
	 * using radius determines what circle is larger
	 * 
	 * @param other circle
	 * @return returns a true or false, if this one is larger than the other
	 */
	public boolean largerThan(Circle other) {
		if (radius >= other.getRadius()) {
			return true;
		}
		return false;
	}

	/**
	 * creates a new rectangle that is the boundaries of a circle
	 * 
	 * @return returns a rectangle surrounding a circle
	 */
	public Rectangle boundingRectangle() {
		int newX = x - radius;
		int newY = y - radius;
		int length = radius * 2;
		return new Rectangle(newX, newY, length, length);
	}

	/**
	 * given two Circles creates a new one containing both Circles, including their
	 * positions, uses some of the rectangle methods
	 * 
	 * @param other some other Circle
	 * @return returns a rectangle containing both previous circles
	 */
	public Rectangle boundingRectangle(Circle other) {
		Rectangle r1 = new Rectangle(x - radius, y - radius, radius * 2, radius * 2); // don't know how to call the
																						// circle in the method
		Rectangle r2 = other.boundingRectangle();

		return r1.boundingRectangle(r2);
	}

	/**
	 * given a circle returns a string describing it
	 * 
	 * @return returns a string describing the circle
	 */
	public String toString() {
		return "r = " + radius + " circle at (" + x + ", " + y + ")";
	}

}