public class LabTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Artist artistT = new Artist("test", "pop", 2000);
        Artist invalidArtist = new Artist(null, " ", 1899);
        check("Artist: getters", artistT.getName().equals("test") && artistT.getGenre().equals("pop") && artistT.getDebutYear() == 2000);
        check("Artist: active after debut", artistT.isActiveIn(2001));
        check("Artist: active in debut year", artistT.isActiveIn(2000));
        check("Artist: inactive before debut", !artistT.isActiveIn(1999));
        check("Artist: unknown name and genre", invalidArtist.getName().equals("Unknown artist") && invalidArtist.getGenre().equals("other"));

        Song songT = new Song("test", artistT, 185);
        Song invalidSong = new Song(" ", null, 3601);
        check("Song: getters", songT.getTitle().equals("test") && songT.getArtist() == artistT && songT.getSeconds() == 185);
        check("Song: minimum duration", new Song("A", artistT, 1).duration().equals("0:01"));
        check("Song: unknown title and artist", invalidSong.getTitle().equals("Untitled") && invalidSong.getArtist().getName().equals("Unknown artist"));

        Playlist playlistT = new Playlist("test", 3);
        Song song1 = new Song("First", artistT, 60);
        check("Playlist: invalid add", !playlistT.add(null) && playlistT.getCount() == 0);
        check("Playlist: empty", playlistT.getCount() == 0 && playlistT.mostPlayed() == null && playlistT.totalSeconds() == 0);
        check("Playlist: add first song", playlistT.add(song1) && playlistT.getCount() == 1 && playlistT.get(0) == song1);
        check("Playlist: minimum capacity", new Playlist("A", 0).getCapacity() == 1);

        Song[] copy = playlistT.getSongs();
        copy[0] = null;
        check("Playlist: changing copy does not change original", playlistT.get(0) == song1);

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
