package assign10;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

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

	public SongPanel(Song song) {
		// set-up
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
}
