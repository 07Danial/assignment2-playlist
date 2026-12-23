public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Night Echo", "rock", 2020);

        Song s1 = new Song("Sunrise", a1, 185);
        Song s2 = new Song("Blue Sky", a1, 210);
        Song s3 = new Song("Danial", a2, 240);
        Song s4 = new Song("Midnight", a2, 195);

        Artist invalidArtist = new Artist(null, null, -10);
        Song invalidSong = new Song(null, null, -5);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("Favorites", 5);
        Playlist p2 = new Playlist("Evening", 4);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p2.playAll();
        p1.playAll();

        s1.like();
        s2.like();

        System.out.println("\nPlaylist 1");
        p1.printReport();

        System.out.println("\nPlaylist 2");
        p2.printReport();

        System.out.println("\nShared song plays:");
        System.out.println(p1.get(0).getPlays());
        System.out.println(p2.get(0).getPlays());

        p1.moveUp(1);
        Song removed = p1.remove(2);

        System.out.println("\nRemoved: " + removed);
        System.out.println("Most played: " + p1.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("Playlist unchanged: "
                + (p1.get(0) != null));

        System.out.println("\nFinal playlist");
        p1.printReport();
    }
}