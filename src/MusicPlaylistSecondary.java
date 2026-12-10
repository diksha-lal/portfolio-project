/**
 * Layered implementations of secondary methods for {@code MusicPlaylist}, using
 * only kernel and Standard methods.
 */
public abstract class MusicPlaylistSecondary implements MusicPlaylist {

    /** Multiplier used to compute hash codes. */
    private static final int HASH_MULTIPLIER = 31;

    /*
     * Common methods (from Object)
     */

    /**
     * Reports whether obj is a playlist with the same songs in the same order.
     *
     * @param obj
     *            the object to compare with this
     * @return true if obj is equal to this
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicPlaylist)) {
            return false;
        }
        MusicPlaylist other = (MusicPlaylist) obj;
        if (this.length() != other.length()) {
            return false;
        }
        boolean same = true;
        for (int i = 0; i < this.length(); i++) {
            Song mine = this.removeSong(i);
            Song theirs = other.removeSong(i);
            if (!mine.title().equals(theirs.title())
                    || !mine.artist().equals(theirs.artist())) {
                same = false;
            }
            this.addSong(i, mine.title(), mine.artist());
            other.addSong(i, theirs.title(), theirs.artist());
        }
        return same;
    }

    /**
     * Computes a hash code consistent with equals.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        int result = 1;
        for (int i = 0; i < this.length(); i++) {
            Song song = this.removeSong(i);
            result = HASH_MULTIPLIER * result + song.title().hashCode();
            result = HASH_MULTIPLIER * result + song.artist().hashCode();
            this.addSong(i, song.title(), song.artist());
        }
        return result;
    }

    /**
     * Builds a string listing the songs in order.
     *
     * @return the string representation of this
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("<");
        for (int i = 0; i < this.length(); i++) {
            Song song = this.removeSong(i);
            if (i > 0) {
                result.append(", ");
            }
            result.append("(" + song.title() + ", " + song.artist() + ")");
            this.addSong(i, song.title(), song.artist());
        }
        result.append(">");
        return result.toString();
    }

    /*
     * Secondary methods
     */

    /**
     * Moves a song by removing it and adding it at its new position.
     *
     * @param from
     *            the current position of the song
     * @param to
     *            the new position of the song
     */
    @Override
    public void moveSong(int from, int to) {
        assert 0 <= from && from < this.length() : "Violation of: valid from";
        assert 0 <= to && to < this.length() : "Violation of: valid to";

        Song song = this.removeSong(from);
        this.addSong(to, song.title(), song.artist());
    }

    /**
     * Swaps two songs using moveSong.
     *
     * @param i
     *            the first position
     * @param j
     *            the second position
     */
    @Override
    public void swapSongs(int i, int j) {
        assert 0 <= i && i < this.length() : "Violation of: valid i";
        assert 0 <= j && j < this.length() : "Violation of: valid j";

        if (i != j) {
            int low = Math.min(i, j);
            int high = Math.max(i, j);
            this.moveSong(high, low);
            this.moveSong(low + 1, high);
        }
    }

    /**
     * Searches every position, putting each song back after checking it.
     *
     * @param title
     *            the title to look for
     * @param artist
     *            the artist to look for
     * @return true if the song is in this playlist
     */
    @Override
    public boolean containsSong(String title, String artist) {
        assert title != null : "Violation of: title is not null";
        assert artist != null : "Violation of: artist is not null";

        boolean found = false;
        for (int i = 0; i < this.length(); i++) {
            Song song = this.removeSong(i);
            if (song.title().equals(title) && song.artist().equals(artist)) {
                found = true;
            }
            this.addSong(i, song.title(), song.artist());
        }
        return found;
    }

    /**
     * Shuffles by swapping each position with a random earlier or equal one.
     */
    @Override
    public void shuffle() {
        for (int i = this.length() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            this.swapSongs(i, j);
        }
    }

    /**
     * Moves the songs of other, front first, to the end of this.
     *
     * @param other
     *            the playlist whose songs are moved
     */
    @Override
    public void append(MusicPlaylist other) {
        assert other != null : "Violation of: other is not null";
        assert other != this : "Violation of: other is not this";

        while (other.length() > 0) {
            Song song = other.removeSong(0);
            this.addSong(this.length(), song.title(), song.artist());
        }
    }
}