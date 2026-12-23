public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count = 0;
    
    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        } else {
            this.name = name;
        }
        if (capacity < 1) {
            songs = new Song[1];
        } else if (capacity > 100) {
            songs = new Song[100];
        } else {
            songs = new Song[capacity];
        }
    }

    public String getName() {
        return name;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song s) {
        if (s != null && count < songs.length) {
            for (int i = 0; i < count; i++) {
                if (songs[i] == s) {
                    return false;
                }
            }
            songs[count] = s;
            count++;
            return true;
        } else {
            return false;
        }
    }

    public Song get(int index) {
        if (0 <= index && index < count) {
            return songs[index];
        } else {
            return null;
        }
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        count--;
        songs[count] = null;
        return removed;
    }

    public boolean moveUp(int index) {
        if (1 <= index && index <= count - 1) {
            Song temp = songs[index];
            songs[index] = songs[index - 1];
            songs[index - 1] = temp;
            return true;
        } else {
            return false;
        }
    }

    public void playAll() {
        for(int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int totalSec = 0;
        for(int i = 0; i < count; i++) {
            totalSec += songs[i].getSeconds();
        }
        return totalSec;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song maxS = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > maxS.getPlays()) {
                maxS = songs[i];
            }
        }
        return maxS;
    }

    public Song[] getSongs() {
        Song[] newSongs = new Song[count];
        for(int i = 0; i < count; i++) {
            newSongs[i] = songs[i];
        }
        return newSongs;
    }

    public String toString() {
        int seconds = totalSeconds();
        return name + " " + count + "/" + getCapacity() + " " + String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public void printReport() {
        System.out.println(toString());
        for(int i = 0; i < count; i++) {
            System.out.println("    " + (i + 1) + " " + songs[i].toString());
        }
        System.out.println("");
    }
}
