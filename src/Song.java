public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays = 0;
    private int likes = 0;
    
    public Song(String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }
        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        } else {
            this.artist = artist;
        }
        if (1 <= seconds && seconds <= 3600) {
            this.seconds = seconds;
        } else {
            this.seconds = 0;
        }
    }

    public String getTitle() {
        return title;
    }
    public Artist getArtist() {
        return artist;
    }
    public int getSeconds() {
        return seconds;
    }
    public int getPlays() {
        return plays;
    }
    public int getLikes() {
        return likes;
    }

    public void play() {
        plays++;
    }
    public boolean like() {
        if (plays == likes) {
            return false;
        } else {
            likes++;
            return true;
        }
    }
    public double likeRate() {
        return (plays != 0) ? (double) likes / plays : 0.0;
    }
    public String duration() {
        return (seconds != 0) ? String.format("%d:%02d", seconds / 60, seconds % 60) : "-:--";
    }

    public String toString() {
        return String.format("%s - %s | %s | Plays: %d | Likes: %d", title, artist.getName(), duration(), plays, likes);
    }
}
