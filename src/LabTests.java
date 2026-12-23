public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        // Normal cases
        check("Artist name", artist.getName().equals("Aru Nova"));
        check("Active in 2020", artist.isActiveIn(2020));

        Song song = new Song("Sunrise", artist, 185);

        check("Duration", song.duration().equals("3:05"));

        song.play();
        check("First like", song.like());
        check("Like rate", song.likeRate() == 1.0);
        check("Extra like rejected", !song.like());

        // Boundary cases
        check("Year 1900",
                new Artist("A", "pop", 1900).getDebutYear() == 1900);

        check("Year 2026",
                new Artist("A", "pop", 2026).getDebutYear() == 2026);

        check("Maximum duration",
                new Song("A", artist, 3600).getSeconds() == 3600);

        check("Minimum capacity",
                new Playlist("A", 0).getCapacity() == 1);

        check("Maximum capacity",
                new Playlist("A", 101).getCapacity() == 100);

        // Invalid cases
        Artist unknown = new Artist(null, " ", 2027);

        check("Unknown artist",
                unknown.getName().equals("Unknown artist"));

        check("Unknown year", unknown.getDebutYear() == 0);

        Song invalid = new Song(" ", null, -1);

        check("Untitled", invalid.getTitle().equals("Untitled"));
        check("Unknown duration", invalid.duration().equals("-:--"));

        Playlist playlist = new Playlist("Test", 3);

        check("Reject null", !playlist.add(null));

        playlist.add(song);

        check("Reject duplicate", !playlist.add(song));
        check("Invalid index", playlist.get(-1) == null);

        Song second = new Song("Second", artist, 120);
        playlist.add(second);

        check("Move up", playlist.moveUp(1));
        check("New order", playlist.get(0) == second);

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("Array is a copy", playlist.get(0) == second);

        check("Remove", playlist.remove(0) == second);
        check("Count after remove", playlist.getCount() == 1);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}