/**
 * Use case: a shared party queue where guests request songs and duplicates are
 * turned away.
 */
public final class PartyQueue {

    /**
     * Songs waiting to be played, next song first.
     */
    private final MusicPlaylist queue = new MusicPlaylist1L();

    /**
     * Adds a request to the end of the queue unless it is already waiting.
     *
     * @param title
     *            the song's title
     * @param artist
     *            the song's artist
     * @return true if the request was added
     */
    public boolean request(String title, String artist) {
        boolean isNew = !this.queue.containsSong(title, artist);
        if (isNew) {
            this.queue.addSong(this.queue.length(), title, artist);
        }
        return isNew;
    }

    /**
     * Plays every waiting song in order, emptying the queue.
     */
    public void playAll() {
        while (this.queue.length() > 0) {
            MusicPlaylistKernel.Song song = this.queue.removeSong(0);
            System.out.println(
                    "Now playing: " + song.title() + " by " + song.artist());
        }
    }

    /**
     * Runs the demonstration.
     *
     * @param args
     *            command-line arguments (not used)
     */
    public static void main(String[] args) {
        PartyQueue party = new PartyQueue();
        party.request("greedy", "Tate McRae");
        party.request("Drag Me Down", "One Direction");
        if (!party.request("greedy", "Tate McRae")) {
            System.out.println("greedy is already in the queue.");
        }
        party.playAll();
    }
}