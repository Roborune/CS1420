package assign11;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import assign11.AudioEvent;
import assign11.ChangeEvent;
import assign11.NoteEvent;
import assign11.SimpleSynthesizer;

/**
 * AudioEvent Object / parent object
 *
 * @author Roanan Hammons
 * @version 2025-2-28
 */
public abstract class AudioEvent implements Comparable<AudioEvent> {

	private int time;
	private int channel;

	/**
	 * Basic AudioEvent object
	 * 
	 * @param time    , the current time or "tick"
	 * @param channel , channel in use
	 */
	public AudioEvent(int time, int channel) {
		this.time = time;
		this.channel = channel;
	}

	/**
	 * @return returns the time variable
	 */
	public int getTime() {
		return time;
	}

	/**
	 * @return returns the channel variable
	 */
	public int getChannel() {
		return channel;
	}

	/**
	 * abstract method, "starts" something
	 * 
	 * @param synth some audio control, don't know quite yet
	 */
	public abstract void execute(SimpleSynthesizer synth);

	/**
	 * abstract method, "ends" something
	 * 
	 * @param synth some audio control, don't know quite yet
	 */
	public abstract void complete(SimpleSynthesizer synth);

	/**
	 * turns an AudioEvent object into a string
	 */
	@Override
	public String toString() {
		return "AudioEvent" + "[" + time + ", " + channel + "]";
	}

	/**
	 * Abstract method of comparing two AudioEvent Objects
	 * AudioEvent.compareTo(AudioEvent)
	 * 
	 * @param other , other AudioEvent Object
	 * @return returns a positive or negative number in order to determine the order
	 *         of AudioEvent objects
	 */
	@Override // "Note: this class has a natural ordering that is inconsistent with equals."
	public abstract int compareTo(AudioEvent other);

	public abstract void writeToFile(FileWriter writer) throws IOException;

	public static AudioEvent loadFromFile(Scanner s) {
		String type = s.next();
		switch (type) {
		case "n": { // Note Event
			int time = s.nextInt();
			int channel = s.nextInt();
			int duration = s.nextInt();
			int pitch = s.nextInt();
			return new NoteEvent(time, channel, duration, pitch);
		}
		case "c": { // Change Event
			int time = s.nextInt();
			int channel = s.nextInt();
			int value = s.nextInt();
			return new ChangeEvent(time, channel, value);
		}
		default:
			throw new RuntimeException("Unknown event type: " + type);
		}
	}

}
