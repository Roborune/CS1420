package assign05;

/**
 * This class creates the data for rectangles, and multiple methods to do
 * varying things with them
 * 
 * @author Roanan Hammons
 * @version 2025-2-15
 */
public class Rectangle {

	private int x;
	private int y;
	private int width;
	private int height;

	/**
	 * Given a blank rectangle has these inputs
	 */
	public Rectangle() {
		x = 0;
		y = 0;
		width = 1;
		height = 1;
	}

	/**
	 * Customizable rectangle
	 * 
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 */
	public Rectangle(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}

	/**
	 * @return returns the x value of the rectangle
	 */
	public int getX() {
		return x;
	}

	/**
	 * @return returns the y value of the rectangle
	 */
	public int getY() {
		return y;
	}

	/**
	 * @return returns the width value of the rectangle
	 */
	public int getWidth() {
		return width;
	}

	/**
	 * @return returns the height value of the rectangle
	 */
	public int getHeight() {
		return height;
	}

	/**
	 * Given new coordinates moves the rectangle to that point
	 * 
	 * @param newX x cord
	 * @param newY y cord
	 */
	public void move(int newX, int newY) {
		x = newX;
		y = newY;
	}

	/**
	 * scales the rectangle with given factors, scale rounds to an int
	 * 
	 * @param xFactor scaling factor for width
	 * @param yFactor scaling factor for height
	 */
	public void scale(double xFactor, double yFactor) {
		width = (int) (width * xFactor);
		height = (int) (height * yFactor);
	}

	/**
	 * @param other rectangle
	 * @return returns a true or false, if this one is larger than the other
	 */
	public boolean largerThan(Rectangle other) {
		int area = height * width;
		int areaOther = (other.getHeight() * other.getWidth());
		if (area >= areaOther) {
			return true;
		}
		return false;
	}

	/**
	 * given two rectangles creates a new one containing both rectangles, including
	 * their positions
	 * 
	 * @param other some other rectangle
	 * @return returns a rectangle containing both previous rectangles
	 */
	public Rectangle boundingRectangle(Rectangle other) {

		int minX = Math.min(x, other.getX()); // gives smallest x
		int minY = Math.min(y, other.getY()); // gives smallest y

		int maxX = Math.max(x + width, other.getX() + other.getWidth()); // gives largest x
		int maxY = Math.max(y + height, other.getY() + other.getHeight()); // gives largest y

		int newX = minX;
		int newY = minY;
		int newWidth = maxX - minX;
		int newHeight = maxY - minY;

		return new Rectangle(newX, newY, newWidth, newHeight);
	}

	/**
	 * given a rectangle returns a string describing it
	 * 
	 * @return returns a string describing the rectangle
	 */
	public String toString() {
		return width + " x " + height + " rectangle at (" + x + ", " + y + ")";
	}

}
