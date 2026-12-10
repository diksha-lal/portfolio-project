import java.util.ArrayList;

/**
 * {@code MusicPlaylist} represented as an {@code ArrayList} of songs, with
 * implementations of primary methods.
 *
 * @convention <pre>
 * $this.entries is not null,
 * no element of $this.entries is null, and
 * every song in $this.entries has a non-null title and a non-null artist
 * </pre>
 * @correspondence <pre>
 * this = the string of (title, artist) pairs of the songs in $this.entries,
 * in the same order (index 0 is the first song in the playlist)
 * </pre>
 */
public final class MusicPlaylist1L extends MusicPlaylistSecondary {

    /**
     * Immutable implementation of {@code Song}.
     *
     * @param title
     *            the song's title
     * @param artist
     *            the song's artist
     */
    private record SimpleSong(String title, String artist) implements Song {
    }

    /**
     * Representation of this.
     */
    private ArrayList<Song> entries;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.entries = new ArrayList<>();
    }

    /**
     * No-argument constructor.
     */
    public MusicPlaylist1L() {
        this.createNewRep();
    }

    /*
     * Standard methods
     */

    @Override
    public MusicPlaylist newInstance() {
        return new MusicPlaylist1L();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(MusicPlaylist source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof MusicPlaylist1L : ""
                + "Violation of: source is of dynamic type MusicPlaylist1L";

        MusicPlaylist1L localSource = (MusicPlaylist1L) source;
        this.entries = localSource.entries;
        localSource.createNewRep();
    }

    /*
     * Kernel methods
     */

    @Override
    public void addSong(int position, String title, String artist) {
        assert 0 <= position && position <= this.entries
                .size() : "Violation of: valid position";
        assert title != null : "Violation of: title is not null";
        assert artist != null : "Violation of: artist is not null";

        this.entries.add(position, new SimpleSong(title, artist));
    }

    @Override
    public Song removeSong(int position) {
        assert 0 <= position && position < this.entries
                .size() : "Violation of: valid position";

        return this.entries.remove(position);
    }

    @Override
    public int length() {
        return this.entries.size();
    }
}