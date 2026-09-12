package assign11;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import assign11.Cell;
import assign11.GridCanvas;
import assign11.Song;

/**
 * 
 * @author Eric Heisler and Ben Jones and Roanan Hammons
 * @version 2025-4-10
 */
public class SongEditor extends GridCanvas {

	private Song song;
	private int currentTrack;
	private double elapsedTime;

	/**
	 *  SongEditors constructor
	 * @param song songs data to be used for the song editor
	 */
	public SongEditor(Song song) {
		super(song.numTracks(), song.getSongLength(), 1, 1);
		this.song = song;
		
		
		setBackground(Color.WHITE);

	}

	/**
	 * sets the length of the song panel
	 * @param length - int length by columns 
	 */
	public void setLength(int length) {
		song.setSongLength(length);
		super.setColumns(length);
	}

	
	/**
	 * 
	 * clears all the song tracks in song
	 */
	public void clear() {
		super.clear(); 
	}

	/**
	 * sets the elapsed time
	 * @param elapsed double time to be set
	 */
	public void setElapsedTime(double elapsed) {
		this.elapsedTime = elapsed;
		repaint();
	}

	
	@Override
	public void paintComponent(Graphics g) {
		setRows(song.numTracks());
		super.paintComponent(g);
		
		
		
		int x = (int) (elapsedTime * getWidth() / song.getSongLength()); //dosn't get called?
		g.setColor(Color.RED);
		g.drawLine(x, 0, x, getHeight());
	}

	// Required by a serializable class (ignore for now)
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;

	@Override
	public void onCellPressed(Cell cell) {
		currentTrack = cell.row;
		setRestrictions(1, song.getTrack(currentTrack).getLength());
	}

	@Override
	public void onCellDragged(Cell cell) {
		if (cell.row != currentTrack) {
			setRestrictions(1, song.getTrack(currentTrack).getLength());
		}
	}

	@Override
	public void onCellReleased(Cell cell) {
		song.addTrackEvent(currentTrack, cell.col);
	}

	@Override
	public void onCellRemoved(Cell cell) {
		song.removeTrackEvent(currentTrack, cell.col);
	}
}
