package assign08;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TrackTester {

	@Test
	public void testTrackConstruct() {
		Track track = new Track(0, 10);
		assertEquals(0, track.getChannel(), "Channel should be as specified");
		assertEquals(10, track.getLength(), "Length should be as specified");
		assertEquals(0, track.getInstrument(), "Default instrument should be 0");
	}
	
	@Test
	public void testTrackSetLength() {
		Track track = new Track(0, 10);
		track.setLength(-1);
		assertEquals(-1, track.getLength(), "Track length should now be -1");
	}
	
	@Test
	public void testTrackSetInstrument() {
		Track track = new Track(0, 10);
		track.setInstrument(-1);
		assertEquals(-1, track.getInstrument(), "Track instrument should now be -1");
	}
	
	@Test
	public void testTrackClear() {
		Track track = new Track(0, 10);
		track.clear();
		BetterDynamicArray<?> sequence = track.getSequence();
		assertEquals(0,sequence.size());


	}

}
