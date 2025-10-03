public class Artist {
    private final String name;
    private final int age;
    private final String[][] releases;

    public Artist(String name, int age, String[][] releases) {
        this.name = name;
        this.age = age;
        this.releases = releases;
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    String[][] getReleases() {
        return releases;
    }

    public void displayArtistInfo() {
        System.out.println("Artist: " + getName() + " (Age: " + getAge() + ")");
        System.out.println();

        String[] categories = {"Albums", "EPs", "Singles"};

        for (int i = 0; i < getReleases().length; i++) {
            System.out.println(categories[i] + ":");
            for (String release : getReleases()[i]) {
                System.out.println("   - " + release);
            }
            System.out.println();
        }
    }
}
