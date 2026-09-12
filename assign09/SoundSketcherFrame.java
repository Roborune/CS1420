package assign09;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JToggleButton;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SoundSketcherFrame extends JFrame implements ActionListener, ChangeListener {

	
	private JToggleButton pauseButton;
	private JSlider tempoSlider;
	
	
	public SoundSketcherFrame() {
		// setting up frame properties
		this.setPreferredSize(new Dimension(800, 800));
		this.setTitle("Sound Sketcher");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		// JButton set-up
		pauseButton = new JToggleButton("Play/Pause");
		JButton saveButton = new JButton("Save");
		JButton loadButton = new JButton("Load");
		JButton addTrackButton = new JButton("Add Track");
		
		pauseButton.addActionListener(this);

		

		// JSlider set-up
		tempoSlider = new JSlider(10, 300, 80);
		tempoSlider.setMajorTickSpacing(290);
		tempoSlider.setMinorTickSpacing(10);
		tempoSlider.setPaintTicks(true);
		tempoSlider.setPaintLabels(true);

		tempoSlider.addChangeListener(this);
		
		// JPanel set-up
		// Top panel
		JPanel topPanel = new JPanel();
		JLabel tempo = new JLabel("Tempo:");
		tempo.setToolTipText("Tempo is the speed in which the notes are played");

		topPanel.add(tempo);
		topPanel.add(tempoSlider);
		topPanel.add(pauseButton);

		JPanel gap = new JPanel();
		gap.setPreferredSize(new Dimension(100, 0));

		topPanel.add(gap);
		topPanel.add(saveButton);
		topPanel.add(loadButton);
		topPanel.add(addTrackButton);

		//Main Panel
		SongPanel songPanel = new SongPanel(new Song());
		songPanel.setBackground(Color.LIGHT_GRAY);
		
		Song song = new Song();
		SimpleSynthesizer synth = new SimpleSynthesizer();
		TrackPanel trackPanel = new TrackPanel(0, song.getTrack(0), synth);
		
		JTabbedPane tabs = new JTabbedPane();
		
		tabs.addTab("Song", songPanel);
		tabs.addTab("Track",trackPanel);
		
		
		//tabs.setSelectedIndex(0); 
		
		// Layout
		setLayout(new BorderLayout());
		add(topPanel, BorderLayout.PAGE_START);
		add(tabs, BorderLayout.CENTER);

		this.pack();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		//use == here because we want to know if it's the same object
		//not an "equivalent" object like we'd check using .equals
		if(e.getSource() == pauseButton){ 
			System.out.println("AHHHH");
		}
		
	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if(e.getSource() == tempoSlider){ 
			int tempoNum = tempoSlider.getValue();
;			System.out.println("Tempo Changed to: "+ tempoNum);
		}		

	}

}
