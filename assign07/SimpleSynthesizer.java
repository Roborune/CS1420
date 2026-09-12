package assign07;

/**
 * A stubbed out implementation of a midi synthesizer.
 *
 * @author Eric Heisler, Ben Jones
 * @version 2025-2-28
 */
public class SimpleSynthesizer {
	/**
     * Stub method, doesn't do anything yet
	 * Sets the volume of a given channel.
	 * The value is clamped between 0 and 127.
	 * This has no effect if the midi system is not available.
	 *
	 * @param channel - to set the volume of
	 * @param volume - value that will be clamped between 0 and 127
	 * @throws IllegalArgumentException if channel index is invalid
	 */
	public void setVolume(int channel, int volume) {
            System.out.println("Set Volume: " + channel + " " + volume);
	}
	/**
     * Stub method, doesn't do anything yet
	 * Begins playing a given pitch on the given channel.
	 * The note will not end until noteOff is called for the same pitch and channel.
	 *
	 * This has no effect if the midi system is not available or if the
	 * channel index is not valid.
	 *
	 * @param channel - to use
	 * @param pitch - to turn on
	 */
	public void noteOn(int channel, int pitch) {
            System.out.println("Note on: " + channel + " " + pitch);
	}
	/**
     * Stub method, doesn't do anything yet
	 * Stops playing a given pitch on a given channel.
	 * If the pitch was not already playing, nothing happens.
	 *
	 * This has no effect if the midi system is not available or if the
	 * channel index is not valid.
	 *
	 * @param channel - to use
	 * @param pitch - to turn off
	 */
	public void noteOff(int channel, int pitch) {
            System.out.println("Note off: " + channel + " " + pitch);
	}

}
