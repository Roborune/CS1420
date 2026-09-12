package assign11;

import java.awt.Dimension;

import assign11.AudioEvent;
import assign11.Cell;
import assign11.ChangeEvent;
import assign11.GridCanvas;
import assign11.Track;

public class VolumeEditor extends GridCanvas {

	private Track track;
	private int rows = 10;

	VolumeEditor(Track track, int rows) {
		super(rows, track.getLength(), 12, 4);
		this.rows = rows;
		this.track = track;
		setRestrictions(1, 1);
		setPreferredSize(new Dimension(1000,150));

	}

	@Override
	public void onCellPressed(Cell cell) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onCellDragged(Cell cell) {
		// TODO Auto-generated method stub

	}

	@Override
	public void onCellReleased(Cell cell) {
		int volume = 127 * cell.row / (rows - 1);
		AudioEvent volumeEvent = new ChangeEvent(cell.col, track.getChannel(), volume);
		track.addEvent(volumeEvent);
		repaint();

	}

	@Override
	public void onCellRemoved(Cell cell) {
		track.removeChangeEventAtTime(cell.col);
	}

	/**
	 *  Changes changeEvent into a cell
	 * @param c ChangeEvent to be changed
	 * @return returns a new cell based on ChangeEvents data
	 */
	public static Cell changeEventToCell(ChangeEvent c) {
		return new Cell(c.getValue() * 10 / 127, c.getTime(), 1, 1);
	}

}
