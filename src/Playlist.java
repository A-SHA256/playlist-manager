import java.util.*;
import java.util.stream.Collectors;

public class Playlist {
    private List<Song> playlist = new ArrayList<>();

    public void addSong(String title, Artist artist, int year, String[] genres) {
        Song s = new Song(title, artist, year, genres);
        playlist.add(s);
    }

    public void removeSong(String title) {
        for (Song s : playlist) {
            if (s.getTitle().equalsIgnoreCase(title)) {
                playlist.remove(s);
                break;
            }
        }
    }

    public void getAllSongsOfArtist(String artist) {
        for (Song s : playlist) {
            if (s.getArtist().getName().equalsIgnoreCase(artist)) {
                s.displaySongInfo();
            }
        }
    }

    public void getAllSongsOfGenre(String... args) {
        Set<String> genreFilter = Arrays.stream(args).map(String::toLowerCase).collect(Collectors.toSet());
        for (Song s : playlist) {
            for (String g : s.getGenres()) {
                if (genreFilter.contains(g.toLowerCase())) {
                    s.displaySongInfo();
                    break;
                }
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(playlist);
    }

    public void sortByYear(int order) {
        Collections.sort(playlist, (a, b) -> order >= 0 ? a.getYear() - b.getYear() : b.getYear() - a.getYear());
    }

    public void showPlaylist() {
        System.out.printf("%-20s %-20s %-6s %-30s%n", "Title", "Artist", "Year", "Genres");
        System.out.println("--------------------------------------------------------------");
        for (Song s : playlist) {
            s.displaySongInfo();
        }
    }
}
