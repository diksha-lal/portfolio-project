# MusicPlaylist

A Java component that models the order of songs in a playlist, built in the OSU
software sequence discipline for CSE 2231.

## Features

- Add and remove songs at any position
- Move, swap, and shuffle songs
- Search by title and artist
- Append one playlist to another

## Example

```java
MusicPlaylist playlist = new MusicPlaylist1L();
playlist.addSong(0, "greedy", "Tate McRae");
playlist.addSong(1, "Night Changes", "One Direction");
playlist.swapSongs(0, 1);
```

## Design

| Layer                 | File                                 |
| --------------------- | ------------------------------------ |
| Kernel interface      | `MusicPlaylistKernel`                |
| Enhanced interface    | `MusicPlaylist`                      |
| Abstract class        | `MusicPlaylistSecondary`             |
| Kernel implementation | `MusicPlaylist1L` (uses `ArrayList`) |

The component is in `src`.

## Use cases

- `src/PartyQueue.java`: a shared song request queue with no duplicates
- `src/SongChart.java`: a ranked chart where position is rank

## Testing

JUnit 4 tests are in `test`. Run them from the Testing
(beaker) panel in VS Code, with `components.jar` and JUnit in `lib`.

- `MusicPlaylist1LTest`: constructor, Standard, and kernel methods
- `MusicPlaylistTest`: secondary and Object methods
