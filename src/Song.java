public class Song {
    private final String title;
    private final Artist artist;
    private final int year;
    private final String[] genres;


    public Song(String title, Artist artist, int year, String[] genres) {
        this.title = title;
        this.artist = artist;
        this.year = year;
        this.genres = genres;
    }

    String getTitle() {
        return title;
    }

    Artist getArtist() {
        return artist;
    }

    int getYear() {
        return year;
    }

    String[] getGenres() {
        return genres;
    }

    void displaySongInfo() {
        System.out.printf("%-20s %-20s %-6d %-30s%n",
                title,
                artist.getName(),
                year,
                String.join(", ", genres));
    }

}
