package assign10;

import java.awt.BorderLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class TrackPanel extends JPanel implements ChangeListener {

	private JSpinner trackLength;
	private JLabel spinnerLabel;
	private JLabel instrumentLabel;
	private TrackEditor trackEditor;

	public TrackPanel(int trackNumber, Track track, SimpleSynthesizer synth) {

		trackEditor = new TrackEditor(trackNumber, track, synth);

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

		add(controlPanel, BorderLayout.PAGE_START);
		add(trackEditor, BorderLayout.CENTER);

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

}
