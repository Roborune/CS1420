package assign11;

import assign11.BetterDynamicArray;
import assign11.SimpleSynthesizer;
import assign11.Song;
import assign11.TimeUtils;
import assign11.Track;
import assign11.TrackEvent;
import assign11.TrackPlayer;

/**
 * Class to handle playing a song on a given synth
 * 
 * @author Ben Jones
 * @version 2025-04-02
 */
public class SongPlayer {

	private TrackPlayer[] playingTracks;
	private long startTimestamp;
	private int tempo;

	/**
	 * Play a song with the given synth
	 * 
	 * @param song  to play
	 * @param synth to play it on
	 */
	public SongPlayer(Song song, SimpleSynthesizer synth) {

		startTimestamp = System.currentTimeMillis();
		tempo = song.getTempo();

		BetterDynamicArray<TrackEvent> trackEvents = song.getTrackSequence();
		// TODO set instrument for each track?
		playingTracks = new TrackPlayer[trackEvents.size()];		
		for (int i = 0; i < trackEvents.size(); i++) {
			TrackEvent event = trackEvents.get(i);
			int trackStartTime = event.getTime();
			int channel = event.getChannel();
			Track track = song.getTrack(channel);
			playingTracks[i] = new TrackPlayer(track, synth, tempo, trackStartTime);
		}
	}

	/**
	 * Stop all tracks in the song now
	 */
	public void stop() {
		for (TrackPlayer tp : playingTracks) {
			tp.stop();
		}
	}

	/**
	 * Are any of the tracks still playing?
	 * 
	 * @return true if any tracks are still playing
	 */
	public boolean isPlaying() {
		for (TrackPlayer playingTrack : playingTracks) {
			if (playingTrack.isPlaying()) {
				return true;
			}
		}

		return false;
	}

	/**
	 * How many ticks are we through the song we're playing?
	 * 
	 * @return number of ticks since we started playing
	 */
	public double getElapsedTime() {
		if (!isPlaying()) {
			return 0;
		}
		return TimeUtils.millisToTics(System.currentTimeMillis() - startTimestamp, tempo);

	}

}
