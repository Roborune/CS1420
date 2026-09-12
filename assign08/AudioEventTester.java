package assign08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for events
 *
 * @author Roanan Hammons
 * @version 2025-2-28
 */
public class AudioEventTester {

	//NoteEvent(int time, int channel, int duration, int pitch)
	//ChangeEvent(int time, int channel, int value)
	//TrackEvent(int time, int channel)
	
	
	//toString Tests
	@Test
	public void NoteStringTest() {
		AudioEvent test = new NoteEvent(0, 2, 100, 1);
		assertEquals("NoteEvent[0, 2, 100, 1]", test.toString());
	}
	
	@Test
	public void ChangeStringTest() {
		AudioEvent test = new ChangeEvent(5, 5, 1);
		assertEquals("ChangeEvent[5, 5, 1]", test.toString());
	}
	
	@Test
	public void TrackStringTest() {
		TrackEvent test = new TrackEvent(0, -1);
		assertEquals("TrackEvent[0, -1]", test.toString());
	}
	
	@Test
	public void NegNoteStringTest() {
		AudioEvent test = new NoteEvent(-1, -10, -10, -1);
		assertEquals("NoteEvent[-1, -10, -10, -1]", test.toString());
	}
	
	@Test
	public void NegChangeStringTest() {
		AudioEvent test = new ChangeEvent(-1, -5, -1);
		assertEquals("ChangeEvent[-1, -5, -1]", test.toString());
	}
	
	
	// compareTo Tests
	
	// NoteEvent
	
	@Test
	public void compareNoteTest() {
		AudioEvent test = new NoteEvent(0, 0, 0, 0);
		AudioEvent other = new NoteEvent(1, 0, 0, 0);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipNoteTest() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		AudioEvent other = new NoteEvent(0, 0, 0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void compareSameNoteTest() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		assertEquals(0, test.compareTo(test));
	}
	
	// ChangeEvent
	
	@Test
	public void compareChangeTest() {
		AudioEvent test = new ChangeEvent(0, 0, 0);
		AudioEvent other = new ChangeEvent(1, 0, 0);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipChangeTest() {
		AudioEvent test = new ChangeEvent(1, 0, 0);
		AudioEvent other = new ChangeEvent(0, 0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void compareSameChangeTest() {
		AudioEvent test = new ChangeEvent(1, 0, 0);
		assertEquals(0, test.compareTo(test));
	}
	
	
	@Test
	public void negCompareNoteTest() {
		AudioEvent test = new NoteEvent(0, 0, 0, 0);
		AudioEvent other = new NoteEvent(-1, 0, 0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void negCompareChangeTest() {
		AudioEvent test = new ChangeEvent(0, 0, 0);
		AudioEvent other = new ChangeEvent(-1, 0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	
	// Mixed
	
	@Test
	public void compareMixTest() {
		AudioEvent test = new NoteEvent(0, 0, 0, 0);
		AudioEvent other = new ChangeEvent(1, 0, 0);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipMixTest() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		AudioEvent other = new ChangeEvent(0, 0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void compareMixTest2() {
		AudioEvent test = new NoteEvent(0, 0, 0, 0);
		AudioEvent other = new ChangeEvent(1, 0, 0);
		assertEquals(1, other.compareTo(test));
	}
	
	@Test
	public void compareFlipMixTest2() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		AudioEvent other = new ChangeEvent(0, 0, 0);
		assertEquals(-1, other.compareTo(test));
	}
	
	@Test
	public void compareSameMixTest() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		AudioEvent other = new ChangeEvent(1, 0, 0);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipSameMixTest() {
		AudioEvent test = new NoteEvent(1, 0, 0, 0);
		AudioEvent other = new ChangeEvent(1, 0, 0);
		assertEquals(1, other.compareTo(test));
	}
	
	
	//TrackEvent
	@Test
	public void compareTrackTest() {
		TrackEvent test = new TrackEvent(1, 0);
		TrackEvent other = new TrackEvent(0, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipTrackTest() {
		TrackEvent test = new TrackEvent(0, 0);
		TrackEvent other = new TrackEvent(1, 0);
		assertEquals(-1, test.compareTo(other));
	}
		
	@Test
	public void compareSameTimeTrackTest() {
		TrackEvent test = new TrackEvent(1, 1);
		TrackEvent other = new TrackEvent(1, 0);
		assertEquals(1, test.compareTo(other));
	}
	
	@Test
	public void compareFlipSameTimeTrackTest() { //gosh the names
		TrackEvent test = new TrackEvent(1, 0);
		TrackEvent other = new TrackEvent(1, 1);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void negCompareTrackTest() {
		TrackEvent test = new TrackEvent(-1, 0);
		TrackEvent other = new TrackEvent(0, 0);
		assertEquals(-1, test.compareTo(other));
	}
	
	@Test
	public void compareSameTrackTest() {
		TrackEvent test = new TrackEvent(1, 0);
		assertEquals(0, test.compareTo(test));
	}
	
	// The Grabbers
	@Test
	public void getTimeTest() {
		NoteEvent test = new NoteEvent(0, 2, 100, 1);
		assertEquals(0, test.getTime());
	}
	
	@Test
	public void getChannelTest() {
		NoteEvent test = new NoteEvent(0, 2, 100, 1);
		assertEquals(2, test.getChannel());
	}
	
	@Test
	public void getDurationTest() {
		NoteEvent test = new NoteEvent(0, 2, 100, 1);
		assertEquals(100, test.getDuration());
	}
	
	@Test
	public void getPitchTest() {
		NoteEvent test = new NoteEvent(0, 2, 100, 1);
		assertEquals(1, test.getPitch());
	}
	
	@Test
	public void getValueTest() {
		ChangeEvent test = new ChangeEvent(0, 2, 500);
		assertEquals(500, test.getValue());
	}
	
	@Test
	public void getTrackTimeTest() {
		TrackEvent test = new TrackEvent(0, 2);
		assertEquals(0, test.getTime());
	}
	
	@Test
	public void getTrackChannelTest() {
		TrackEvent test = new TrackEvent(0, 2);
		assertEquals(2, test.getChannel());
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
