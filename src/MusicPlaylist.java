/**
 * {@code MusicPlaylistKernel} enhanced with secondary methods.
 */
public interface MusicPlaylist extends MusicPlaylistKernel {

    /**
     * Moves a song from one position to another.
     *
     * @param from
     *            the current position of the song
     * @param to
     *            the new position of the song
     * @updates this
     * @requires 0 <= from and from < |this| and 0 <= to and to < |this|
     * @ensures [the song at position from in #this is at position to in this,
     *          and all other songs keep their relative order]
     */
    void moveSong(int from, int to);

    /**
     * Swaps the songs at two positions.
     *
     * @param i
     *            the first position
     * @param j
     *            the second position
     * @updates this
     * @requires 0 <= i and i < |this| and 0 <= j and j < |this|
     * @ensures [this is #this with the songs at positions i and j exchanged]
     */
    void swapSongs(int i, int j);

    /**
     * Reports whether a song with this title and artist is in the playlist.
     *
     * @param title
     *            the title to look for
     * @param artist
     *            the artist to look for
     * @return true if the song is in this playlist
     * @ensures containsSong = ((title, artist) is in entries(this))
     */
    boolean containsSong(String title, String artist);

    /**
     * Randomly reorders the songs.
     *
     * @updates this
     * @ensures this is a permutation of #this
     */
    void shuffle();

    /**
     * Moves all songs from another playlist to the end of this one.
     *
     * @param other
     *            the playlist whose songs are moved
     * @updates this
     * @clears other
     * @requires other is not this
     * @ensures this = #this * #other
     */
    void append(MusicPlaylist other);
}