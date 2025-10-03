//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Playlist p = new Playlist();

        //ARTISTS
        Artist janeRemover = new Artist("Jane Remover", 25, new String[][]{
                {"Teen Week", "Frailty", "Census Designated", "Revengeseekerz"},
                {"No Words, Just a Picture of Me"},
                {"JRJRJR", "How To Teleport"}
        });

        Artist edSheeran = new Artist("Ed Sheeran", 32, new String[][]{
                {"Divide", "Equals"},
                {"Songs I Wrote With Amy"},
                {"Shape of You", "Perfect", "Bad Habits"}
        });

        Artist billieEilish = new Artist("Billie Eilish", 21, new String[][]{
                {"When We All Fall Asleep, Where Do We Go?", "Happier Than Ever"},
                {"Don't Smile at Me"},
                {"Bad Guy", "Therefore I Am"}
        });

        Artist theWeeknd = new Artist("The Weeknd", 33, new String[][]{
                {"After Hours", "Dawn FM"},
                {"My Dear Melancholy"},
                {"Blinding Lights", "Save Your Tears"}
        });

        Artist taylorSwift = new Artist("Taylor Swift", 33, new String[][]{
                {"Midnights", "Folklore", "Evermore"},
                {"Beautiful Eyes"},
                {"Anti-Hero", "Cardigan", "Willow"}
        });

        // Jane Remover
        p.addSong("How To Teleport",
                janeRemover,
                2024,
                new String[]{"Hyperpop", "Experimental"}
        );

        p.addSong("JRJRJR",
                janeRemover,
                2025,
                new String[]{"Hyperpop", "Experimental"}
        );

        // Ed Sheeran
        p.addSong("Shape of You",
                edSheeran,
                2017,
                new String[]{"Pop", "Dancehall", "Tropical House"}
        );

        // Billie Eilish
        p.addSong("Bad Guy",
                billieEilish,
                2019,
                new String[]{"Pop", "Electropop"}
        );

        // The Weeknd
        p.addSong("Blinding Lights",
                theWeeknd,
                2020,
                new String[]{"Synthwave", "Pop", "R&B"}
        );

        // Taylor Swift
        p.addSong("Anti-Hero",
                taylorSwift,
                2022,
                new String[]{"Pop", "Synth-pop"}
        );

        // ORIGINAL
        System.out.println("ORIGINAL PLAYLIST");
        p.showPlaylist();
        System.out.println();

        // BY ARTIST NAME
        System.out.println("BY ARTIST NAME");
        p.getAllSongsOfArtist("Jane Remover");
        System.out.println();

        // BY GENRE
        System.out.println("BY GENRE");
        p.getAllSongsOfGenre("synthwave", "electropop");
        System.out.println();

        // SORTED ASCENDING
        p.sortByYear(1);
        System.out.println("SORTED ASCENDING PLAYLIST");
        p.showPlaylist();
        System.out.println();

        // SORTED DESCENDING
        p.sortByYear(-1);
        System.out.println("SORTED DESCENDING PLAYLIST");
        p.showPlaylist();
        System.out.println();

        // SONG REMOVED
        p.removeSong("Anti-Hero");
        System.out.println("SONG REMOVED PLAYLIST");
        p.showPlaylist();
        System.out.println();

        // SHUFFLED
        p.shuffle();
        System.out.println("SHUFFLED PLAYLIST");
        p.showPlaylist();
        System.out.println();

        //ARTIST INFO
        System.out.println("ARTIST INFO");
        janeRemover.displayArtistInfo();
        System.out.println();
    }
}