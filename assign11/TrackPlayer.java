package assign11;

import java.util.Timer;
import java.util.TimerTask;

import assign11.AudioEvent;
import assign11.BetterDynamicArray;
import assign11.NoteEvent;
import assign11.SimpleSynthesizer;
import assign11.TimeUtils;
import assign11.Track;

/**
 * Play a Track using the system MIDI system using the SimpleSynthesizer class
 * 
 * @author Ben Jones
 * @version 2025-04-02
 */
public class TrackPlayer {

	private Timer timer;
	private BetterDynamicArray<AudioEvent> audioEvents;
	private SimpleSynthesizer synth;
	private boolean running;
	private long startTimestamp;
	private int tempo;

	/**
	 * Create a track and schedule the notes/change events in it to run
	 * 
	 * @param track     track to play
	 * @param synth     synth to play it on
	 * @param tempo     speed the track should be played at (BPM)
	 * @param startTime how many ticks to wait before starting
	 */
	public TrackPlayer(Track track, SimpleSynthesizer synth, int tempo, int startTime) {
		timer = new Timer();
		audioEvents = track.getSequence();
		this.synth = synth;
		running = true;
		startTimestamp = System.currentTimeMillis();
		this.tempo = tempo;
		synth.setInstrument(track.getChannel(), track.getInstrument());
		for (int aei = 0; aei < audioEvents.size(); aei++) {
			AudioEvent ae = audioEvents.get(aei);
			timer.schedule(new EventExecutionTask(ae, true, synth),
					TimeUtils.ticsToMillis(startTime + ae.getTime(), tempo));
			if (ae instanceof NoteEvent) {
				// could rely on this doing nothing for ChangeEvents...
				timer.schedule(new EventExecutionTask(ae, false, synth),
						TimeUtils.ticsToMillis(startTime + ae.getTime() + ((NoteEvent) ae).getDuration(), tempo));

			}
		}

		timer.schedule(new EndSignal(), TimeUtils.ticsToMillis(startTime + track.getLength(), tempo));
	}

	/**
	 * Stop all playing notes and cancel any future notes
	 */
	public void stop() {
		timer.cancel();
		running = false;
		
		for (int i = 0; i < audioEvents.size(); i++) {
			audioEvents.get(i).complete(synth);
		}
	}

	/**
	 * Is the track currently being played?
	 * 
	 * @return true if there are notes to come
	 */
	public boolean isPlaying() {
		return running;
	}

	/**
	 * The elapsed time is the time since the sequence last started. If the sequence
	 * has not started or has ended, this returns zero. The time is in tics, which
	 * differs from milliseconds if the speed factor is not 1.0.
	 *
	 * @return elapsed time in ticks
	 */
	public double getElapsedTime() {
		if (!running) {
			return 0;
		}
		return TimeUtils.millisToTics(System.currentTimeMillis() - startTimestamp, tempo);
	}

	/**
	 * A TimerTask that executes or completes an event.
	 */
	private static class EventExecutionTask extends TimerTask {
		private AudioEvent event;
		private boolean isStarting;
		private SimpleSynthesizer synth;

		/**
		 * Creates a new task with the given state
		 * 
		 * @param event      - to execute
		 * @param isStarting - true to call execute, false to call complete
		 */
		public EventExecutionTask(AudioEvent event, boolean isStarting, SimpleSynthesizer synth) {
			this.event = event;
			this.isStarting = isStarting;
			this.synth = synth;
		}

		/**
		 * Calls the event's execute or complete method.
		 */
		@Override
		public void run() {
			if (isStarting)
				event.execute(synth);
			else
				event.complete(synth);
		}
	}

	/**
	 * A TimerTask that runs at the end of the sequence.
	 */
	private class EndSignal extends TimerTask {
		/**
		 * Restarts the sequence if looping.
		 */
		@Override
		public void run() { // cleanup
			running = false;
			timer.cancel();
		}
	}
}
