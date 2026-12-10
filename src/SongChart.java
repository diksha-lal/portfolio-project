/**
 * Use case: a ranked song chart, where a song's position is its rank.
 */
public final class SongChart {

    /**
     * Charting songs, with rank 1 at position 0.
     */
    private final MusicPlaylist ranking = new MusicPlaylist1L();

    /**
     * Adds a song at the bottom of the chart.
     *
     * @param title
     *            the song's title
     * @param artist
     *            the song's artist
     */
    public void debut(String title, String artist) {
        this.ranking.addSong(this.ranking.length(), title, artist);
    }

    /**
     * Moves the song at the given rank up one place.
     *
     * @param rank
     *            the current rank of the song
     * @requires 1 < rank and rank <= number of songs in this
     */
    public void climb(int rank) {
        assert rank > 1 : "Violation of: rank > 1";
        this.ranking.swapSongs(rank - 1, rank - 2);
    }

    /**
     * Prints the chart from first to last.
     */
    public void print() {
        for (int i = 0; i < this.ranking.length(); i++) {
            MusicPlaylistKernel.Song song = this.ranking.removeSong(i);
            System.out.println(
                    "#" + (i + 1) + " " + song.title() + " - " + song.artist());
            this.ranking.addSong(i, song.title(), song.artist());
        }
    }

    /**
     * Runs the demonstration.
     *
     * @param args
     *            command-line arguments (not used)
     */
    public static void main(String[] args) {
        SongChart chart = new SongChart();
        chart.debut("Story of My Life", "One Direction");
        chart.debut("exes", "Tate McRae");
        chart.debut("Night Changes", "One Direction");
        System.out.println("Last week:");
        chart.print();
        chart.climb(3);
        chart.climb(2);
        System.out.println("\nThis week:");
        chart.print();
    }
}