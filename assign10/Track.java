package assign10;

/**
 * This class is made for Tracks - sequence of notes
 * 
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class Track {

	private int channel;
	private int instrument;
	private int length;
	private BetterDynamicArray<AudioEvent> sequence;

	/**
	 * Tracks constructor instrument defaults to 0 sequence is a default blank
	 * dynamic array
	 * 
	 * @param channel given channel for this track
	 * @param length  given length of the channel
	 */
	public Track(int channel, int length) {
		this.channel = channel;
		this.length = length;
		instrument = 0;
		this.sequence = new BetterDynamicArray<>();
	}

	/**
	 * 
	 * @return returns tracks length
	 */
	public int getLength() {
		return length;
	}

	/**
	 * changes the tracks length
	 * 
	 * @param newLength the new length of the channel (has no protection against
	 *                  negative values)
	 */
	public void setLength(int newLength) {
		length = newLength;
	}

	/**
	 * 
	 * @return returns the channel value of the track
	 */
	public int getChannel() {
		return channel;
	}

	/**
	 * 
	 * @return returns the instrument of the track
	 */
	public int getInstrument() {
		return instrument;
	}

	/**
	 * changes the instruments value
	 * 
	 * @param newInstrument new value for the instrument
	 */
	public void setInstrument(int newInstrument) {
		instrument = newInstrument;
	}

	/**
	 * 
	 */
	public void clear() {
		sequence.clear();
	}

	/**
	 * 
	 * @return returns the sequence of the track
	 */
	public BetterDynamicArray<AudioEvent> getSequence() {
		return sequence;
	}

	/**
	 * updates the tracks sequence to a new dynamic array
	 * 
	 * @param newSequence new BetterDynamicArray to replace the previous sequence
	 */
	public void updateSequence(BetterDynamicArray<AudioEvent> newSequence) {
		sequence = newSequence;
	}

	/**
	 * adds a audioEvent onto the sequence of the track
	 * 
	 * @param ae an audio event to add onto the track
	 */
	public void addEvent(AudioEvent ae) {
		sequence.add(ae);
	}

	/**
	 * finds tracks with matching time and pitch then removes them
	 * 
	 * @param time  time of the track within the sequence to check
	 * @param pitch pitch of the track within the sequence to check
	 */
	public void removeNoteAtTime(int time, int pitch) {

		for (int i = 0; i < sequence.size(); i++) {

			if (sequence.get(i) instanceof NoteEvent event) {
				if (event.getTime() == time && event.getPitch() == pitch) {
					sequence.remove(i);
				}
			}
		}
	}

}
