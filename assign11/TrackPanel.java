package assign11;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import assign11.AudioEvent;
import assign11.BetterDynamicArray;
import assign11.Cell;
import assign11.NoteEvent;
import assign11.SimpleSynthesizer;
import assign11.Track;
import assign11.TrackEditor;
import assign11.TrackPlayer;
import assign11.VolumeEditor;

/**
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class TrackPanel extends JPanel implements ChangeListener {

	private JSpinner trackLength;
	private JLabel spinnerLabel;
	private JLabel instrumentLabel;
	private TrackEditor trackEditor;
	private VolumeEditor volumeEditor;
	private SimpleSynthesizer synth;
	private Track track;

	public TrackPanel(int trackNumber, Track track, SimpleSynthesizer synth) {
		
		this.track = track;
		this.synth = synth;

		trackEditor = new TrackEditor(track, synth);
		volumeEditor = new VolumeEditor(track, 10);

		trackLength = new JSpinner(new SpinnerNumberModel(16, 4, 1024, 4));
		trackLength.addChangeListener((ChangeEvent e) -> {
			trackEditor.setLength((int) trackLength.getValue());
		});

		spinnerLabel = new JLabel("Tick Length: ");
		instrumentLabel = new JLabel("Instrument: ");

		JComboBox<String> instruments = new JComboBox<String>(synth.getInstrumentNames());

		JPanel spinnerPanel = new JPanel();
		spinnerLabel.setToolTipText("Ticks are the smallest unit of duration note can have");
		spinnerPanel.add(spinnerLabel);
		spinnerPanel.add(trackLength);

		JPanel instrumentPanel = new JPanel();
		instrumentPanel.add(instrumentLabel);
		instrumentPanel.add(instruments);

		JPanel controlPanel = new JPanel();
		setLayout(new BorderLayout());
		controlPanel.add(spinnerPanel, BorderLayout.WEST);
		controlPanel.add(instrumentPanel, BorderLayout.EAST);

		JPanel volumePanel = new JPanel(new BorderLayout());
		volumePanel.add(volumeEditor, BorderLayout.PAGE_START);

		add(controlPanel, BorderLayout.PAGE_START);
		add(trackEditor, BorderLayout.CENTER);
		add(volumePanel, BorderLayout.PAGE_END);
		
		updateCells();
		
	}

	public void startPlaying(TrackPlayer player) {
		// update this 60 times/second
		Timer timer = new Timer(1000 / 60, ae -> {
			if (player.isPlaying()) {
				trackEditor.setElapsedTime(player.getElapsedTime());

			} else {
				trackEditor.setElapsedTime(-1); // stop it
				((Timer) ae.getSource()).stop();
			}
		});
		timer.start();
	}

	@Override
	public void stateChanged(ChangeEvent e) {

	}

	/**
	 * updates cells on trackPanel from data stored
	 */
	public void updateCells() {
		  BetterDynamicArray<AudioEvent> events = track.getSequence();
	        for(int i = 0; i < events.size(); i++) {
	            AudioEvent event = events.get(i);
	            if(event instanceof NoteEvent n) { 
	               trackEditor.addCell(new Cell(n));
	            } else if(event instanceof assign11.ChangeEvent c) { 
	                volumeEditor.addCell(VolumeEditor.changeEventToCell(c));
	            }
	        }
	}

}
