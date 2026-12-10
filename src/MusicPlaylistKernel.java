import components.standard.Standard;

/**
 * Music playlist kernel component with primary methods.
 *
 * @mathmodel type MusicPlaylistKernel is modeled by a string of songs, where
 *            each song is a (title, artist) pair
 * @initially this = {@code <>}
 */
public interface MusicPlaylistKernel extends Standard<MusicPlaylist> {

    /**
     * A song: a title and an artist. Songs are immutable.
     */
    interface Song {

        /**
         * Reports the title of this song.
         *
         * @return the title
         * @ensures title = [the title of this song]
         */
        String title();

        /**
         * Reports the artist of this song.
         *
         * @return the artist
         * @ensures artist = [the artist of this song]
         */
        String artist();
    }

    /**
     * Adds a new song with the given title and artist at the given position.
     *
     * @param position
     *            where to add the song, counting from 0
     * @param title
     *            the song's title
     * @param artist
     *            the song's artist
     * @updates this
     * @requires 0 <= position and position <= |this|
     * @ensures this = #this[0, position) * <(title, artist)> * #this[position,
     *          |#this|)
     */
    void addSong(int position, String title, String artist);

    /**
     * Removes and returns the song at the given position.
     *
     * @param position
     *            the position of the song to remove, counting from 0
     * @return the removed song
     * @updates this
     * @requires 0 <= position and position < |this|
     * @ensures removeSong = [the song at position in #this] and this = [#this
     *          with that song taken out]
     */
    Song removeSong(int position);

    /**
     * Reports the number of songs in this playlist.
     *
     * @return the number of songs
     * @ensures length = |this|
     */
    int length();
}