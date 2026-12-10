import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Test;

/**
 * Tests the constructor, Standard methods, and kernel methods of
 * {@code MusicPlaylist1L}.
 */
public class MusicPlaylist1LTest {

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

    /** The constructor makes an empty playlist. */
    @Test
    public void testConstructor() {
        assertEquals(0, create().length());
    }

    /** newInstance makes a separate empty playlist and keeps this. */
    @Test
    public void testNewInstance() {
        MusicPlaylist p = create("A");
        MusicPlaylist q = p.newInstance();
        assertNotSame(p, q);
        assertEquals(create(), q);
        assertEquals(create("A"), p);
    }

    /** clear empties the playlist, which can then be reused. */
    @Test
    public void testClear() {
        MusicPlaylist p = create("A", "B");
        p.clear();
        assertEquals(create(), p);
        p.addSong(0, "C", "artist");
        assertEquals(create("C"), p);
    }

    /** transferFrom moves the songs and empties the source. */
    @Test
    public void testTransferFrom() {
        MusicPlaylist source = create("A", "B");
        MusicPlaylist target = create("C");
        target.transferFrom(source);
        assertEquals(create("A", "B"), target);
        assertEquals(create(), source);
        source.addSong(0, "D", "artist");
        assertEquals(create("A", "B"), target);
    }

    /** addSong works at the front, middle, and end. */
    @Test
    public void testAddSong() {
        MusicPlaylist p = create();
        p.addSong(0, "B", "artist");
        p.addSong(0, "A", "artist");
        p.addSong(2, "D", "artist");
        p.addSong(2, "C", "artist");
        assertEquals(create("A", "B", "C", "D"), p);
    }

    /** removeSong returns the right song from the front, middle, and end. */
    @Test
    public void testRemoveSong() {
        MusicPlaylist p = create("A", "B", "C", "D");
        assertEquals("B", p.removeSong(1).title());
        assertEquals("D", p.removeSong(2).title());
        assertEquals("A", p.removeSong(0).title());
        assertEquals(create("C"), p);
        assertEquals("artist", p.removeSong(0).artist());
        assertEquals(create(), p);
    }

    /** length counts songs without changing them. */
    @Test
    public void testLength() {
        MusicPlaylist p = create("A", "B", "A");
        assertEquals(3, p.length());
        assertEquals(create("A", "B", "A"), p);
    }
}