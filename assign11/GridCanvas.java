package assign11;

import javax.swing.*;

import assign11.BetterDynamicArray;
import assign11.Cell;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/**
 * A grid of rectangles that can be clicked and dragged to draw cells. Creating
 * or removing a cell results in some task being performed. That task must be
 * specified by the subclass.
 *
 * @author Eric Heisler, Ben Jones and Roanan Hammons
 * @version 2025-04-07
 */
public abstract class GridCanvas extends JPanel implements MouseListener, MouseMotionListener {
	// Grid information
	private int columns, rows;
	private int columnMajorTickSpacing, rowMajorTickSpacing;
	private int rowRestriction, colRestriction;
	// The collection of cells (active, colored rectangles)
	// you can modify the default color in Cell.java
	private BetterDynamicArray<Cell> cells;

	// These are useful for keeping track of a cell currently being drawn.
	private boolean drawing;
	private int currentRow, currentColumn, currentWidth, currentHeight;

	/**
	 * Construct a grid with a given configuration.
	 *
	 * @param rows                   - number of rows
	 * @param columns                - number of columns
	 * @param rowMajorTickSpacing    - where darker lines will be drawn
	 * @param columnMajorTickSpacing - where darker lines will be drawn
	 */
	public GridCanvas(int rows, int columns, int rowMajorTickSpacing, int columnMajorTickSpacing) {
		this.rows = rows;
		this.columns = columns;
		this.rowMajorTickSpacing = rowMajorTickSpacing;
		this.columnMajorTickSpacing = columnMajorTickSpacing;

		drawing = false;
		currentRow = -1;
		currentColumn = -1;
		currentWidth = -1;
		currentHeight = -1;
		rowRestriction = -1;
		colRestriction = -1;
		cells = new BetterDynamicArray<Cell>();

		setPreferredSize(new Dimension(800, 800));
		setBackground(Color.LIGHT_GRAY);
		addMouseListener(this);
		addMouseMotionListener(this);

	}

	/**
	 * Set the number of columns in the grid. Then repaint the component. If the
	 * number is < 1, set to 1.
	 *
	 * @param columns - new number of columns
	 */
	public void setColumns(int columns) {
		if (columns < 1) {
			columns = 1;
		}
		this.columns = columns;
		repaint();
	}

	/**
	 * Set the number of rows in the grid. Then repaint the component. If the number
	 * is < 1, set to 1.
	 *
	 * @param rows - new number of rows
	 */
	public void setRows(int rows) {
		if (rows < 1) {
			rows = 1;
		}
		this.rows = rows;
		repaint();
	}

	/**
	 * Set restrictions for the width or height of cells. Setting to a non-positive
	 * number means that dimension is not restricted. Will repaint the component
	 * after updating them
	 *
	 * @param rowRestriction - height of cells or unrestricted if not positive
	 * @param colRestriction - width of cells or unrestricted if not positive
	 */
	public void setRestrictions(int rowRestriction, int colRestriction) {
		this.rowRestriction = rowRestriction;
		this.colRestriction = colRestriction;
		repaint();
	}

	/**
	 * Adds a cell to the collection with the given position and size. Then repaints
	 * the component. This is where colors can be set.
	 *
	 * @param cell The cell to add
	 */
	public void addCell(Cell cell) {
		cells.add(cell);
		repaint();
	}

	/**
	 * Clears the collection of selected cells. Then repaints the component.
	 */
	public void clear() {
		cells.clear();
		repaint();
	}

	/**
	 * This method is called by the system when a component needs to be painted.
	 * Which can be at one of three times: --when the component first appears --
	 * when the size of the component changes (including resizing by the user) --
	 * when repaint() is called
	 *
	 * Partially overrides the paintComponent method of JPanel.
	 *
	 * @param g -- graphics context to draw onto
	 */
	public void paintComponent(Graphics g) {

		super.paintComponent(g);

		g.setColor(Color.DARK_GRAY);

		for (int r = 0; r <= rows; r++) {
			g.drawLine(0, rowToPixel(r), getWidth(), rowToPixel(r));
		}

		for (int c = 0; c <= columns; c++) {
			g.drawLine(colToPixel(c), 0, colToPixel(c), getHeight());
		}

		//Major ticks

		for (int r = 0; r <= rows; r += rowMajorTickSpacing) {
			g.drawRect(0, rowToPixel(r) - 1, getWidth(), rowToPixel(r) + 1);
		}

		for (int c = 0; c <= columns; c += columnMajorTickSpacing) {
			g.drawRect(colToPixel(c) - 1, 0, colToPixel(c) + 1, getHeight());
		}


		g.setColor(new Color(135, 206, 250));

		for (int i = 0; i < cells.size(); i++) {
			Cell cell = cells.get(i);
			int x = colToPixel(cell.col);
			int y = rowToPixel(cell.row + cell.rowSpan);
			int width = colToPixel(cell.col + cell.colSpan) - x;
			int height = rowToPixel(cell.row) - y; // why is it like this :anguish:

			g.fillRect(x, y, width, height);
		}

		// If the mouse is currently making a cell, draw it as a preview.
		g.setColor(new Color(155, 226, 250));

		int x = colToPixel(currentColumn);
		int y = rowToPixel(currentRow + currentHeight);
		int width = colToPixel(currentColumn + currentWidth) - colToPixel(currentColumn);
		int height = rowToPixel(currentRow) - rowToPixel(currentRow + currentHeight);
		
		if (x <= x + width && y <= y + height) {
			g.fillRect(x, y, width, height);
		}

	}

	//////////////////////////////////////////////////////////////////////
	// Abstract methods to be implemented in SongEditor and TrackEditor.
	//////////////////////////////////////////////////////////////////////
	/**
	 * This is called when a mouse button is pressed on a given cell. This is NOT
	 * for the MouseListener interface. It will be implemented in your subclasses.
	 *
	 * @param cell the Cell the mouse was pressed in
	 */
	public abstract void onCellPressed(Cell cell);

	/**
	 * This is called when a mouse is dragged onto a given cell while the button is
	 * pressed. This is NOT for the MouseMotionListener interface. It will be
	 * implemented in your subclasses.
	 *
	 * @param cell The cell the mouse is in right now, as its beind dragged
	 */
	public abstract void onCellDragged(Cell cell);

	/**
	 * This is called when a mouse is released on a given cell. This is NOT for the
	 * MouseListener interface. It will be implemented in your subclasses.
	 *
	 * @param cell the cell the mouse was released over
	 */
	public abstract void onCellReleased(Cell cell);

	/**
	 * This is called when a cell is removed from the collection.
	 *
	 * @param cell the cell to be removed
	 */
	public abstract void onCellRemoved(Cell cell);

	//////////////////////////////////////////////////////////////////////
	// The following are methods from the mouse listening interfaces.
	// They are used for drawing cells. Note that they each call one
	// of the abstract methods.
	//////////////////////////////////////////////////////////////////////
	/**
	 * This is called when a mouse button is pressed. Initialize values for a
	 * preview cell and call onCellPressed before repainting.
	 */
	@Override
	public void mousePressed(MouseEvent e) {
		if (e.getButton() == 1) {
			drawing = true;
			currentRow = pixelToRow(e.getY());
			currentColumn = pixelToCol(e.getX());
			onCellPressed(new Cell(currentRow, currentColumn, 1, 1));
			currentHeight = Math.max(1, rowRestriction);
			currentWidth = Math.max(1, colRestriction);

			repaint();
		}
	}

	/**
	 * This is called when a mouse is moved while a button is pressed. Update values
	 * for the preview cell and call onCellDragged before repainting.
	 */
	@Override
	public void mouseDragged(MouseEvent e) {
		if (drawing) {
			if (rowRestriction > 0)
				currentRow = pixelToRow(e.getY());
			else
				currentHeight = pixelToRow(e.getY()) - currentRow + 1;
			if (colRestriction > 0)
				currentColumn = pixelToCol(e.getX());
			else
				currentWidth = pixelToCol(e.getX()) - currentColumn + 1;
			onCellDragged(new Cell(currentRow, currentColumn, currentHeight, currentWidth));
			repaint();
		}
	}

	/**
	 * This is called when a mouse button is released. If there is a valid preview
	 * cell, add it to the collection and call onCellReleased before repainting.
	 */
	@Override
	public void mouseReleased(MouseEvent e) {
		if (drawing) {
			if (currentHeight > 0 && currentWidth > 0) {
				addCell(new Cell(currentRow, currentColumn, currentHeight, currentWidth));
			}
			onCellReleased(new Cell(currentRow, currentColumn, currentHeight, currentWidth));
			currentRow = -1;
			currentColumn = -1;
			currentWidth = -1;
			currentHeight = -1;
			drawing = false;
			repaint();
		}
	}

	/**
	 * This is called when a mouse button is clicked. This is specifically for
	 * removal of a cell when any mouse button other than the left button is
	 * clicked. All cells matching this position are removed and onCellRemoved is
	 * called before repainting.
	 */
	@Override
	public void mouseClicked(MouseEvent e) {
		if (e.getButton() > 1) {
			// remove all cells from the list with this row and column
			int row = pixelToRow(e.getY());
			int col = pixelToCol(e.getX());
			for (int i = 0; i < cells.size(); i++) {
				Cell cell = cells.get(i);
				// same row, but anywhere in the column range
				if (cell.row == row && col >= cell.col && col < cell.col + cell.colSpan) {
					onCellRemoved(cell);
					cells.remove(i);
					i--;

				}
			}

			repaint();
		}
	}

	// You can use the following methods in your project if you want.
	// They are not required for this assignment.
	@Override
	public void mouseEntered(MouseEvent e) {
	} // currently unused

	@Override
	public void mouseExited(MouseEvent e) {
	} // currently unused

	@Override
	public void mouseMoved(MouseEvent e) {
	} // currently unused
		//////////////////////////////////////////////////////////////////////
		// Private helper methods and Cell class below.
		// You can modify if desired, but you don't need to.
		//////////////////////////////////////////////////////////////////////

	/**
	 * Converts a row index to pixel y value of the BOTTOM edge of the row.
	 *
	 * @param row - index
	 * @return pixel y value of the top edge
	 */
	private int rowToPixel(int row) {
		return getHeight() - row * getHeight() / rows;
	}

	/**
	 * Converts a column index to pixel x value of the left side of the column.
	 *
	 * @param col - column index
	 * @return pixel x value of the left side
	 */
	private int colToPixel(int col) {
		return col * getWidth() / (columns);
	}

	/**
	 * Converts a pixel y value to a row index.
	 *
	 * @param py - pixel y value
	 * @return index of row containing that pixel
	 */
	private int pixelToRow(int py) {
		return rows * (getHeight() - 1 - py) / getHeight();
	}

	/**
	 * Converts a pixel x value to a column index.
	 *
	 * @param px - pixel x value
	 * @return index of column containing that pixel
	 */
	private int pixelToCol(int px) {
		return columns * px / getWidth();
	}

	// Required by a serializable class (ignore for now)
	private static final long serialVersionUID = 1L;
}
