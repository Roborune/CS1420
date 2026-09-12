package assign09;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SongPanel extends JPanel implements ChangeListener {

//	private JSpinner 
	private JSpinner songLength;
	private JLabel spinnerLabel;
	
	public SongPanel(Song song) {
		// set-up
		SongEditor panel = new SongEditor(song);
		songLength = new JSpinner(new SpinnerNumberModel(16, 4, 1024, 4));
		spinnerLabel = new JLabel("Tick Length: ");

		// layout
		JPanel spinnerPanel = new JPanel();
		spinnerLabel.setToolTipText("Ticks are the smallest unit of duration note can have");

		spinnerPanel.add(spinnerLabel);
		spinnerPanel.add(songLength);

		JPanel main = new JPanel();
		main.add(panel);

		setLayout(new BorderLayout());
		add(spinnerPanel, BorderLayout.LINE_START);
		add(main, BorderLayout.CENTER);
		
		

	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if(e.getSource() == songLength){ 
			System.out.println("Song Length Changed");
		}		
	}
}
