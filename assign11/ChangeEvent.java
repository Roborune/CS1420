package assign11;

import java.io.FileWriter;
import java.io.IOException;

import assign11.AudioEvent;
import assign11.ChangeEvent;
import assign11.SimpleSynthesizer;

/**
 *
 * @author Roanan Hammons
 * @version 2025-2-28
 */
public class ChangeEvent extends AudioEvent {

	private int value;

	/**
	 * Abstract
	 * 
	 * extension of AudioEvent objects
	 * 
	 * @param time    time of object
	 * @param channel channel object lies
	 * @param value   "change" amount
	 */
	public ChangeEvent(int time, int channel, int value) {
		super(time, channel);
		this.value = value;
	}

	/**
	 * @return value variable
	 */
	public int getValue() {
		return value;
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
		synth.setVolume(getChannel(), value);
	}

	/**
	 * Ends this AudioEvent object
	 */
	@Override
	public void complete(SimpleSynthesizer synth) {
	}

	/**
	 * turns an AudioEvent object into a string
	 */
	@Override
	public String toString() {
		return "ChangeEvent[" + getTime() + ", " + getChannel() + ", " + value + "]";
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
		if (other instanceof ChangeEvent) {
			return 0;
		} else {
			return 1;
		}
	}

	/**
	 * Writes changeEvent into a save-able line
	 * 
	 * @param writer given a FileWriter writes ChangeEvents data for saving
	 * @throws IOException 
	 */
	@Override
	public void writeToFile(FileWriter writer) throws IOException {
		writer.write("c " + getTime() + " " + getChannel() + " " + value + "\n");
	}
}
