package assign11;

import java.io.FileWriter;
import java.io.IOException;

import assign11.AudioEvent;
import assign11.NoteEvent;
import assign11.SimpleSynthesizer;

/**
 *
 * @author Roanan Hammons
 * @version 2025-2-28
 */
public class NoteEvent extends AudioEvent {

	private int duration;
	private int pitch;

	/**
	 * Abstract
	 * 
	 * extension of AudioEvent objects
	 * 
	 * @param time     current time of object
	 * @param channel  the channel the object lies on
	 * @param duration duration of object
	 * @param pitch    pitch of note
	 */
	public NoteEvent(int time, int channel, int duration, int pitch) {
		super(time, channel);
		this.pitch = pitch;
		this.duration = duration;
	}

	/**
	 * @return returns duration variable
	 */
	public int getDuration() {
		return duration;
	}

	/**
	 * @return returns pitch variable
	 */
	public int getPitch() {
		return pitch;
	}

	/**
	 * Abstract
	 * 
	 * Starts this AudioEvent object
	 * 
	 * @param synth some audio control, don't know quite yet
	 */
	@Override
	public void execute(SimpleSynthesizer synth) {
		synth.noteOn(getChannel(), pitch);
	}

	/**
	 * Abstract
	 * 
	 * Ends this AudioEvent object
	 * 
	 * @param synth some audio control, don't know quite yet
	 */
	@Override
	public void complete(SimpleSynthesizer synth) {
		synth.noteOff(getChannel(), pitch);
	}

	/**
	 * turns an AudioEvent object into a string
	 */
	@Override
	public String toString() {
		return "NoteEvent[" + getTime() + ", " + getChannel() + ", " + duration + ", " + pitch + "]";
	}

	/**
	 * Abstract method of comparing two AudioEvent Objects
	 * AudioEvent.compareTo(AudioEvent)
	 * 
	 * @param other , other AudioEvent object
	 * @return returns a positive or negative number in order to determine the order
	 *         of AudioEvent objects
	 */
	@Override
	public int compareTo(AudioEvent other) {
		if (this.getTime() != other.getTime()) {
			return Integer.compare(this.getTime(), other.getTime());
		}
		if (other instanceof NoteEvent) {
			return 0;
		} else {
			return -1;
		}
	}

	/**
	 * Writes NoteEvent into a save-able line
	 * 
	 * @param writer given a FileWriter writes NoteEvent data for saving
	 * @throws IOException
	 */
	@Override
	public void writeToFile(FileWriter writer) throws IOException {
		writer.write("n " + getTime() + " " + getChannel() + " " + duration + " " + pitch + "\n");
	}
}
