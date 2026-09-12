package assign11;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import assign11.BetterDynamicArray;
import assign11.Cell;
import assign11.Song;
import assign11.SongEditor;
import assign11.SongPlayer;
import assign11.TrackEvent;

/**
 * 
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class SongPanel extends JPanel implements ChangeListener {

//	private JSpinner 
	private JSpinner songLength;
	private JLabel spinnerLabel;
	private SongEditor songEditor;
	private Song song;

	public SongPanel(Song song) {
		// set-up
		this.song = song;
		songEditor = new SongEditor(song);
		songLength = new JSpinner(new SpinnerNumberModel(16, 4, 1024, 4));
		spinnerLabel = new JLabel("Tick Length: ");
		songLength.addChangeListener((ChangeEvent e) -> {
			songEditor.setLength((int) songLength.getValue());
		});

		// layout
		JPanel spinnerPanel = new JPanel();
		spinnerLabel.setToolTipText("Ticks are the smallest unit of duration note can have");

		spinnerPanel.add(spinnerLabel);
		spinnerPanel.add(songLength);



		setLayout(new BorderLayout());
		add(spinnerPanel, BorderLayout.LINE_START);
		add(songEditor, BorderLayout.CENTER);
		

	}

	/**
	 * starts the song player
	 * 
	 * @param songPlayer SongPlayer class
	 */
	public void startPlaying(SongPlayer songPlayer) {
		// update this 60 times/second
		Timer timer = new Timer(1000 / 60, ae -> {
			if (songPlayer.isPlaying()) {
				songEditor.setElapsedTime(songPlayer.getElapsedTime());
			} else {
				// trackEditor.setElapsedTime(-1); //stop it
				((Timer) ae.getSource()).stop();
			}
		});
		timer.start();
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		// TODO Auto-generated method stub
	}
	
	/**
	 * updates cells on songPanel using data stored
	 */
	public void updateCells() {
		 BetterDynamicArray<TrackEvent> events = song.getTrackSequence();
	        for(int i = 0; i < events.size(); i++) {
	            TrackEvent event = events.get(i);
	            songEditor.addCell(new Cell(event.getChannel(), event.getTime(), 1, song.getTrack(event.getChannel()).getLength()));
	            
	        }
	}

	public void clearSong() {
		songEditor.clear();
	}
	
	
}
