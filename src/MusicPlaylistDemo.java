import java.util.ArrayList;
import java.util.List;

/**
 * Proof of concept for MusicPlaylistDemo: an ordered collection of songs.
 */
public final class MusicPlaylistDemo {

    /**
     * An immutable song. Records provide equals() automatically.
     *
     * @param title
     *            the song's title
     * @param artist
     *            the song's artist
     */
    public record Song(String title, String artist) {
        @Override
        public String toString() {
            return this.title + " by " + this.artist;
        }
    }

    /** Representation: songs in play order. */
    private final List<Song> songs;

    /** Creates an empty playlist. */
    public MusicPlaylistDemo() {
        this.songs = new ArrayList<>();
    }

    // Kernel-style methods

    /**
     * Adds song at position, where 0 <= position <= length().
     *
     * @param position
     *            where to add the song
     * @param song
     *            the song to add
     */
    public void addSong(int position, Song song) {
        this.songs.add(position, song);
    }

    /**
     * Removes and returns the song at position, 0 <= position < length().
     *
     * @param position
     *            the position of the song to remove
     * @return the removed song
     */
    public Song removeSong(int position) {
        return this.songs.remove(position);
    }

    /**
     * Reports the number of songs.
     *
     * @return the number of songs
     */
    public int length() {
        return this.songs.size();
    }

    // Secondary-style methods, built only on the methods above

    /**
     * Moves the song at position from so that it ends up at position to.
     *
     * @param from
     *            the song's current position
     * @param to
     *            the song's new position
     */
    public void moveSong(int from, int to) {
        Song song = this.removeSong(from);
        this.addSong(to, song);
    }

    /**
     * Swaps the songs at positions i and j.
     *
     * @param i
     *            the first position
     * @param j
     *            the second position
     */
    public void swapSongs(int i, int j) {
        if (i != j) {
            int low = Math.min(i, j);
            int high = Math.max(i, j);
            this.moveSong(high, low);
            this.moveSong(low + 1, high);
        }
    }

    /**
     * Reports whether song is in the playlist, leaving the order unchanged.
     *
     * @param song
     *            the song to look for
     * @return true if the song is in the playlist
     */
    public boolean containsSong(Song song) {
        boolean found = false;
        for (int i = 0; i < this.length(); i++) {
            Song current = this.removeSong(i);
            if (current.equals(song)) {
                found = true;
            }
            this.addSong(i, current);
        }
        return found;
    }

    /** Randomly reorders the songs. */
    public void shuffle() {
        for (int i = this.length() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            this.swapSongs(i, j);
        }
    }

    /**
     * Moves all songs from other to the end of this. other must not be this.
     *
     * @param other
     *            the playlist to empty into this one
     */
    public void append(MusicPlaylistDemo other) {
        while (other.length() > 0) {
            this.addSong(this.length(), other.removeSong(0));
        }
    }

    @Override
    public String toString() {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < this.songs.size(); i++) {
            lines.add("  " + (i + 1) + ". " + this.songs.get(i));
        }
        String result = "  (empty)";
        if (!lines.isEmpty()) {
            result = String.join("\n", lines);
        }
        return result;
    }

    /**
     * Demonstrates building and rearranging playlists.
     *
     * @param args
     *            the command-line arguments (not used)
     */
    public static void main(String[] args) {
        MusicPlaylistDemo study = new MusicPlaylistDemo();
        Song nightChanges = new Song("Night Changes", "One Direction");
        study.addSong(0, nightChanges);
        study.addSong(1, new Song("you broke me first", "Tate McRae"));
        study.addSong(2, new Song("Story of My Life", "One Direction"));
        System.out.println("Study playlist:\n" + study);

        study.moveSong(2, 0);
        System.out.println("\nMoved the last song to the top:\n" + study);

        study.swapSongs(0, 2);
        System.out.println("\nSwapped first and last:\n" + study);

        System.out.println("\nContains " + nightChanges + "? "
                + study.containsSong(nightChanges));

        MusicPlaylistDemo gym = new MusicPlaylistDemo();
        gym.addSong(0, new Song("greedy", "Tate McRae"));
        gym.addSong(1, new Song("What Makes You Beautiful", "One Direction"));
        study.append(gym);
        System.out.println("\nAppended the gym playlist:\n" + study);
        System.out.println("\nGym playlist is now:\n" + gym);

        study.shuffle();
        System.out.println("\nShuffled:\n" + study);

        Song removed = study.removeSong(0);
        System.out.println("\nRemoved " + removed + "; " + study.length()
                + " songs left:\n" + study);
    }
}