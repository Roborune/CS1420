package assign11;

/**
 * 
 * @author Roanan Hammons
 * @version 2025-4-10
 */
import java.awt.Color;
import java.awt.Graphics;
import java.util.Vector;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import assign11.Cell;
import assign11.GridCanvas;
import assign11.NoteEvent;
import assign11.SimpleSynthesizer;
import assign11.Track;

/**
 * 
 * Documentation intentionally omitted.
 * 
 * @author Eric Heisler and Ben Jones
 * @version 2025-03-19
 */
public class TrackEditor extends GridCanvas {

	private Track track;
	private SimpleSynthesizer synth;
	private int currentPitch;
	private double elapsedTime;

	public TrackEditor(Track track, SimpleSynthesizer synth) {
		super(120, track.getLength(), 12, 4);
		this.track = track;
		this.synth = synth;
		
		setRestrictions(1,-1);

		setBackground(Color.WHITE);
	}

	// Required by a serializable class (ignore for now)
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 * @param length int to change to length to
	 */
	public void setLength(int length) {
		track.setLength(length);
		super.setColumns(length);
	}

	/**
	 * 
	 * @return returns tracks length
	 */
	public int getLength() {
		return track.getLength();
	}

	/**
	 * clears all tracks on the sequence
	 */
	public void clear() {
		super.clear();
		track.clear();
	}

	/**
	 * tracks time passed
	 * @param elapsed
	 */
	public void setElapsedTime(double elapsed) {
		this.elapsedTime = elapsed;
		repaint();
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		int x = (int) (elapsedTime * getWidth() / track.getLength());
		g.setColor(Color.RED);
		g.drawLine(x, 0, x, getHeight());
	}

	@Override
	public void onCellPressed(Cell cell) {
		currentPitch = cell.row;
		synth.noteOn(track.getChannel(), currentPitch);
	}

	@Override
	public void onCellDragged(Cell cell) {
		if (cell.row != currentPitch) {
			synth.noteOff(track.getChannel(), currentPitch);
			currentPitch = cell.row;
			synth.noteOn(track.getChannel(), currentPitch);

		}
	}

	@Override
	public void onCellReleased(Cell cell) {
		if (cell.colSpan > 0) {
			track.addEvent(new NoteEvent(cell.col, track.getChannel(), cell.rowSpan, cell.row));
		}
	}

	@Override
	public void onCellRemoved(Cell cell) {
		track.removeNoteAtTime(cell.col, cell.row);
	}

}
