package assign11;

import java.awt.*;

import assign11.ChangeEvent;
import assign11.NoteEvent;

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
    
    /**
     * creates a cell based on noteEvent parameters
     * @param note Given a noteEvent creates a cell
     */
    public Cell(NoteEvent note) {
        this.row = note.getPitch();
        this.col = note.getTime();
        this.rowSpan =  1;
        this.colSpan = note.getDuration();
    }
    

    /**
     * creates a cell based on changeEvent parameters
     * @param change Given a changeEvent creates a cell
     */
    public Cell(ChangeEvent change) {
        this.row = change.getValue() * 10 / 127;
        this.col = change.getTime();
        this.rowSpan =  1;
        this.colSpan = 1;
    } 

}
