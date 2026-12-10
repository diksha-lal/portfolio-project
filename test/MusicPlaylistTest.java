import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests the methods implemented in {@code MusicPlaylistSecondary}.
 */
public class MusicPlaylistTest {

    /**
     * Creates a playlist whose songs have the given titles.
     *
     * @param titles
     *            the titles, in order
     * @return the new playlist
     */
    private static MusicPlaylist create(String... titles) {
        MusicPlaylist p = new MusicPlaylist1L();
        for (String title : titles) {
            p.addSong(p.length(), title, "artist");
        }
        return p;
    }

    /** equals is true for matching playlists and restores both. */
    @Test
    public void testEqualsSame() {
        MusicPlaylist p = create("A", "B");
        MusicPlaylist q = create("A", "B");
        assertTrue(p.equals(q));
        assertTrue(p.equals(p));
        assertTrue(create().equals(create()));
        assertEquals("<(A, artist), (B, artist)>", p.toString());
        assertEquals("<(A, artist), (B, artist)>", q.toString());
    }

    /** equals notices order, length, title, artist, and type. */
    @Test
    public void testEqualsDifferent() {
        MusicPlaylist p = create("A", "B");
        MusicPlaylist otherArtist = create("A");
        otherArtist.addSong(1, "B", "someone else");
        assertNotEquals(p, create("B", "A"));
        assertNotEquals(p, create("A"));
        assertNotEquals(p, create("A", "C"));
        assertNotEquals(p, otherArtist);
        assertFalse(p.equals("A"));
        assertFalse(p.equals(null));
    }

    /** Equal playlists have equal hash codes and are unchanged. */
    @Test
    public void testHashCode() {
        MusicPlaylist p = create("A", "B");
        assertEquals(create("A", "B").hashCode(), p.hashCode());
        assertEquals(create("A", "B"), p);
    }

    /** toString lists songs in order without changing them. */
    @Test
    public void testToString() {
        assertEquals("<>", create().toString());
        MusicPlaylist p = create("A", "B");
        assertEquals("<(A, artist), (B, artist)>", p.toString());
        assertEquals(create("A", "B"), p);
    }

    /** moveSong moves forward, backward, and to the same place. */
    @Test
    public void testMoveSong() {
        MusicPlaylist p = create("A", "B", "C");
        p.moveSong(0, 2);
        assertEquals(create("B", "C", "A"), p);
        p.moveSong(2, 0);
        assertEquals(create("A", "B", "C"), p);
        p.moveSong(1, 1);
        assertEquals(create("A", "B", "C"), p);
    }

    /** swapSongs handles far, adjacent, reversed, and equal positions. */
    @Test
    public void testSwapSongs() {
        MusicPlaylist p = create("A", "B", "C", "D");
        p.swapSongs(0, 3);
        assertEquals(create("D", "B", "C", "A"), p);
        p.swapSongs(2, 1);
        assertEquals(create("D", "C", "B", "A"), p);
        p.swapSongs(2, 2);
        assertEquals(create("D", "C", "B", "A"), p);
    }

    /** containsSong checks title and artist and restores the playlist. */
    @Test
    public void testContainsSong() {
        MusicPlaylist p = create("A", "B");
        assertTrue(p.containsSong("A", "artist"));
        assertTrue(p.containsSong("B", "artist"));
        assertFalse(p.containsSong("C", "artist"));
        assertFalse(p.containsSong("A", "someone else"));
        assertFalse(create().containsSong("A", "artist"));
        assertEquals(create("A", "B"), p);
    }

    /** shuffle keeps exactly the same songs. */
    @Test
    public void testShuffle() {
        MusicPlaylist p = create("A", "B", "C");
        p.shuffle();
        assertEquals(3, p.length());
        assertTrue(p.containsSong("A", "artist"));
        assertTrue(p.containsSong("B", "artist"));
        assertTrue(p.containsSong("C", "artist"));
    }

    /** shuffle leaves empty and one-song playlists unchanged. */
    @Test
    public void testShuffleSmall() {
        MusicPlaylist empty = create();
        MusicPlaylist one = create("A");
        empty.shuffle();
        one.shuffle();
        assertEquals(create(), empty);
        assertEquals(create("A"), one);
    }

    /** append moves all songs in order and empties the argument. */
    @Test
    public void testAppend() {
        MusicPlaylist p = create("A");
        MusicPlaylist q = create("B", "C");
        p.append(q);
        assertEquals(create("A", "B", "C"), p);
        assertEquals(create(), q);
        p.append(q);
        assertEquals(create("A", "B", "C"), p);
    }
}