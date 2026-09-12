package assign08;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SongTester {

	@Test
	public void testSongConstruct() {
		Song song = new Song();
		assertEquals(120, song.getTempo(), "default tempo should be 120");
		assertEquals(32, song.getSongLength(), "default length should be 32");
	}
	
	@Test
	public void testSongGetTrack() {
		Song song = new Song();
		Track test = song.getTrack(0);
		assertEquals(0, test.getChannel(), "default track should be channel 0,");
		assertEquals(8, test.getLength(), "default track should have length 8");

	}
	
	@Test
	public void testSongAddTrack() {
		Song song = new Song();
		song.addTrack();
		assertTrue(2 == song.numTracks(), "after adding a track to a default song there should be 2 tracks");
	}

	@Test
	public void testSongNumTrack() {
		Song song = new Song();
		assertTrue(1 == song.numTracks(), "default tracks should be 1");
	}
	
	@Test
	public void testSongSetTempo() {
		Song song = new Song();
		song.setTempo(-120);
		assertTrue(-120 == song.getTempo(), "tempo should now be -120");
	}
	
	@Test
	public void testSongSetLength() {
		Song song = new Song();
		song.setSongLength(-1);
		assertTrue(-1 == song.getSongLength(), "length should now be -1");
	}
	
	
	


}
