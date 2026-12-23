//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("artist1", "genre1", 2001);
        Artist artist2 = new Artist("artist2", "genre2", 2002);

        Song song1 = new Song("song1", artist1, 61);
        Song song2 = new Song("song2", artist1, 62);
        Song song3 = new Song("song3", artist2, 63);
        Song mukhali = new Song("Mukhali", artist2, 64);

        Artist inArtist = new Artist(null,null, 2077);
        Song inSong = new Song("", null, 7777);
        System.out.println(inArtist.toString());
        System.out.println(inSong.toString());

        Playlist playlist1 = new Playlist("playlist1", 5);
        Playlist playlist2 = new Playlist("playlist2", 5);
        playlist1.add(mukhali);
        playlist2.add(mukhali);
        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();
        mukhali.like();
        mukhali.like();

        playlist1.printReport();
        playlist2.printReport();

        System.out.println((playlist1.get(0).getPlays() == playlist2.get(0).getPlays()) ? "Share the same song" : "Something went wrong!");

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist1.moveUp(2);
        System.out.println("Removed: " + playlist1.remove(3));
        System.out.println("Most played: " + playlist1.mostPlayed());

        Song[] copy_playist1 = playlist1.getSongs();
        copy_playist1[2] = null;
        System.out.println((copy_playist1[2] != playlist1.get(2)) ? "It is a copy" : "Points to the same object!");
    }
}