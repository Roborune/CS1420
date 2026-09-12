package assign10;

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

/**
 * 
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class SoundSketcherFrame extends JFrame implements ActionListener, ChangeListener {

	private JToggleButton pauseButton;
	private JSlider tempoSlider;
	private SongPlayer songPlayer;
	private TrackPlayer trackPlayer;
	private JTabbedPane tabs;
	private SongPanel songPanel;
	private TrackPanel trackPanel;
	private Song song;
	private Track track;
	private SimpleSynthesizer synth;
	private BetterDynamicArray<TrackPanel> trackPanels;
	private JButton addTrackButton;
	private JButton saveButton;
	private JButton loadButton;

	public SoundSketcherFrame() {
		// setting up frame properties
		this.setPreferredSize(new Dimension(1000, 925));
		this.setTitle("Sound Sketcher");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		// JButton set-up
		pauseButton = new JToggleButton("Play/Pause");
		saveButton = new JButton("Save");
		loadButton = new JButton("Load");
		addTrackButton = new JButton("Add Track");

		
		trackPanels = new BetterDynamicArray<>();
		
		pauseButton.addActionListener(this);
		addTrackButton.addActionListener((ActionEvent ae) -> {
			int trackNum = song.addTrack();
			trackPanels.add(new TrackPanel(trackPanels.size(), song.getTrack(trackNum), synth));

			tabs.insertTab("Track " + (trackPanels.size()), null, trackPanels.get(trackPanels.size() - 1), null,
					tabs.getTabCount());
			tabs.setSelectedIndex(tabs.getTabCount() - 1);

		});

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

		// Main Panel
		song = new Song();
		songPanel = new SongPanel(song);
		songPanel.setPreferredSize(new Dimension(getWidth(), getHeight()));

		songPanel.setBackground(Color.LIGHT_GRAY);

		synth = new SimpleSynthesizer();
		trackPanel = new TrackPanel(0, song.getTrack(0), synth);
		trackPanels.add(trackPanel);

		tabs = new JTabbedPane();

		tabs.addTab("Song", songPanel);
		tabs.addTab("Track 1", trackPanels.get(0));

		// tabs.setSelectedIndex(0);

		// Layout
		setLayout(new BorderLayout());
		add(topPanel, BorderLayout.PAGE_START);
		add(tabs, BorderLayout.CENTER);

		this.pack();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// use == here because we want to know if it's the same object
		// not an "equivalent" object like we'd check using .equals
		if (e.getSource() == pauseButton) {
			if (trackPlayer != null) {
				trackPlayer.stop();
				trackPlayer = null;
			}
			if (songPlayer != null) {
				songPlayer.stop();
				songPlayer = null;
			}
			int tab = tabs.getSelectedIndex();
		
			if (pauseButton.isSelected()) {
				if (tab == 0) {
					songPlayer = new SongPlayer(song, synth);
					songPanel.startPlaying(songPlayer);

				} else {
					trackPlayer = new TrackPlayer(song.getTrack(tab - 1), synth, song.getTempo(), 0);
					trackPanels.get(tab-1).startPlaying(trackPlayer);
				}
			}

		}

	}

	@Override
	public void stateChanged(ChangeEvent e) {
		if (e.getSource() == tempoSlider) {
			song.setTempo(tempoSlider.getValue());
		}

	}

}
