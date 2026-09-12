package assign11;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import assign11.TrackEvent;

/**
 *
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class TrackEvent implements Comparable<TrackEvent> {

	private int time;
	private int channel;

	/**
	 * 
	 * @param time    current time of object
	 * @param channel channel the object lies on
	 */
	public TrackEvent(int time, int channel) {
		this.time = time;
		this.channel = channel;
	}

	/**
	 * @return time variable
	 */
	public int getTime() {
		return time;
	}

	/**
	 * @return channel variable
	 */
	public int getChannel() {
		return channel;
	}

	/**
	 * turns an AudioEvent object into a string
	 */
	@Override
	public String toString() {
		return "TrackEvent[" + time + ", " + channel + "]";
	}

	/**
	 * Abstract method of comparing two AudioEvent Objects
	 * AudioEvent.compareTo(AudioEvent)
	 * 
	 * @param other , other AudioEvent object
	 * @return returns a positive or negative number in order to determine the order
	 *         of AudioEvent objects, if time equal returns compared channel
	 *         variable
	 */
	@Override
	public int compareTo(TrackEvent other) {
		if (this.time != other.time) {
			return Integer.compare(this.time, other.time);
		}
		if (this.channel != other.channel) {
			return Integer.compare(this.channel, other.channel);
		}
		return 0;
	}

	/**
	 * checks if two trackEvents are equal
	 * @param obj other trackEvent to be compared
	 * @return returns true or false whether events are equal
	 */
	public boolean equals(TrackEvent obj) {
		if (this.time == obj.time && this.channel == obj.time) {
			return true;
		}
		return false;

	}

	/**
	 * writes track event data to a file
	 * 
	 * @param writer FileWriter writes trackEvents data to file
	 * @throws IOException
	 */
	public void writeToFile(FileWriter writer) throws IOException {
		writer.write(time + " " + channel + "\n");
	}

	/**
	 * 
	 * @param s Scanner s reads from file to create new TrackEvent
	 * @return returns new trackEvent from data given
	 */
	public static TrackEvent loadFromFile(Scanner s) {
		int time = s.nextInt();
		int channel = s.nextInt();
		return new TrackEvent(time, channel);
	}
}
