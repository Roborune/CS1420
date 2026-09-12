
package assign10;

/**
 * This class is made for songs a collection of tracks to be played
 * 
 * @author Roanan Hammons
 * @version 2025-4-10
 */
public class Song {

	private BetterDynamicArray<Track> tracks;
	private BetterDynamicArray<TrackEvent> trackSequence;
	private int tempo;
	private int length;

	/**
	 * Song Constructor, Default tempo is 120 Default length is 32
	 * 
	 * instantiates a track with the default of channel 0 and length 8
	 */
	public Song() {
		tempo = 120;
		length = 32;
		this.tracks = new BetterDynamicArray<>();
		this.trackSequence = new BetterDynamicArray<>();

		Track defaultTrack = new Track(0, 8);
		tracks.add(defaultTrack);
	}

	/**
	 * 
	 * @param index - int location of track in dynamicArray
	 * @return returns the track in the given index location
	 * @throws IndexOutOfBoundsException if the given index is out of bounds
	 */
	public Track getTrack(int index) {
		return tracks.get(index);
	}

	/**
	 * adds a default track into the tracks dynamic array, channel changes depending
	 * on the size of the tracks array
	 * 
	 * @return returns the channel value of the newly added track
	 */
	public int addTrack() { // works because it starts at 0
		int channel = tracks.size();
		tracks.add(new Track(channel, 8));
		return channel;
	}

	/**
	 *
	 * @return returns the number of tracks in tracks
	 */
	public int numTracks() {
		return tracks.size();
	}

	/**
	 * 
	 * @return returns the tempo of the song
	 */
	public int getTempo() {
		return tempo;
	}

	/**
	 * sets the tempo to a given new tempo
	 * 
	 * @param newTempo - new tempo to override the previous
	 */
	public void setTempo(int newTempo) {
		tempo = newTempo;
	}

	/**
	 * 
	 * @return returns the songs length
	 */
	public int getSongLength() {
		return length;
	}

	/**
	 * sets a new song length
	 * 
	 * @param newLength - int to overwrite the previous length
	 */
	public void setSongLength(int newLength) {
		length = newLength;
	}

	/**
	 * 
	 * @return returns the track sequence as a dynamic array
	 */
	public BetterDynamicArray<TrackEvent> getTrackSequence() {
		return trackSequence;
	}

	/**
	 * adds a new track event into the tracks array with given channel and length
	 * 
	 * What happens if you create a new track with the same channel and length as
	 * another?
	 * 
	 * @param channel given channel variable
	 * @param time    given length variable
	 */
	public void addTrackEvent(int channel, int time) {
		trackSequence.add(new TrackEvent(time, channel));
	}

	/**
	 * using a previous method removes a track from the sequence
	 * 
	 * @param currentTrack the current tracks channel
	 * @param col          the starting time of the track
	 */
	public void removeTrackEvent(int currentTrack, int col) {
		for (int i = 0; i < trackSequence.size(); i++) {
			if (trackSequence.get(i).equals(new TrackEvent(col, currentTrack))) {
				trackSequence.remove(i);
			}
		}
	}

}