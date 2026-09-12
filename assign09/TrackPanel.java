package assign09;

import java.awt.BorderLayout;


import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class TrackPanel extends JPanel implements ChangeListener {


	private JSpinner trackLength;
	private JLabel spinnerLabel;
	private JLabel instrumentLabel;

	public TrackPanel(int trackNumber, Track track, SimpleSynthesizer synth) {

		TrackEditor trackEditor = new TrackEditor(trackNumber, track, synth);

		trackLength = new JSpinner(new SpinnerNumberModel(16, 4, 1024, 4));
		trackLength.addChangeListener(this);

		spinnerLabel = new JLabel("Tick Length: ");
		instrumentLabel = new JLabel("Instrument: ");

		JComboBox<String> instruments = new JComboBox<String>(synth.getInstrumentNames());



		JPanel spinnerPanel = new JPanel();
		spinnerLabel.setToolTipText("Ticks are the smallest unit of duration note can have");
		spinnerPanel.add(spinnerLabel);
		spinnerPanel.add(trackLength);

		JPanel controlPanel = new JPanel();
		controlPanel.add(instrumentLabel);
		controlPanel.add(instruments);


		setLayout(new BorderLayout());
		add(spinnerPanel, BorderLayout.LINE_START);
		add(controlPanel, BorderLayout.LINE_END);

		add(trackEditor, BorderLayout.CENTER);

	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if(e.getSource() == trackLength) { 
			System.out.println("Track Length Changed");
		}		
	}

}
