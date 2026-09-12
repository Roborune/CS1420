package assign10;

import java.awt.*;

/**
 * Represents a colored cell in the grid.
 * This is a "POD" class meaning that there's no abstraction
 * All members are public and expected to be modified directly
 *
 * @author Eric Heisler and Ben Jones
 * @version 2025-04-02
 */
public class Cell {
    public int row;
    public int col;
    public int rowSpan;
    public int colSpan;
    public Color color;

    /**
     * Constructs a cell object
     *
     * @param row     - vertical position
     * @param col     - horizontal position
     * @param rowSpan - height
     * @param colSpan - width
     */
    public Cell(int row, int col, int rowSpan, int colSpan) {
        this.row = row;
        this.col = col;
        this.rowSpan = rowSpan;
        this.colSpan = colSpan;
        this.color = new Color(200, 30, 30); // change as desired
    }

}
