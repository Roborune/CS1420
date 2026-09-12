package assign09;

import java.awt.Color;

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
 * @version 2025-3-19
 */
public class SongEditor extends JPanel{

	public SongEditor(Song song) {
		JLabel label = new JLabel("Song editor placeholder");
		setBackground(Color.WHITE);

		add(label);
	}

	
	// Required by a serializable class (ignore for now)
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;
}
