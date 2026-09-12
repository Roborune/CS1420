package assign09;

import java.awt.Color;
import java.util.Vector;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This is a temporary placeholder class.
 * You will create this class in the next assignment.
 * DO NOT MODIFY THIS CLASS
 * 
 * Documentation intentionally omitted.
 * 
 * @author Eric Heisler and Ben Jones
 * @version 2025-03-19
 */
public class TrackEditor extends JPanel{

	public TrackEditor(int trackNumber, Track track, SimpleSynthesizer synth) {
		JLabel label = new JLabel("Track Editor placeholder");
		add(label);
		setBackground(Color.WHITE);
	}

	// Required by a serializable class (ignore for now)
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;
}
