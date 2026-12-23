# Playlist

## Description

This project is a simple music playlist management system written in Java. The Artist class stores immutable information about an artist, while the Song class stores song information and manages plays and likes. The Playlist class stores songs in a fixed-size array and allows adding, removing, moving and playing songs, as well as calculating total duration and finding the most played song. Main demonstrates the functionality of these classes, including shared song objects between playlists. Lastly, LabTests verifies normal, boundary, and invalid cases.

## How to run

Java 17 or newer. Run commands from the repository root assignment2-playlist/:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

## Screenshots

### Program demonstration

![Main](docs/screenshots/main.png)

### Tests

![Tests](docs/screenshots/test.png)

## UML Class Diagram

![UML](docs/classes.png)

## Questions

### Why may getArtist() return the object itself, while getSongs() must return a new array?

The Artist object is immutable because all its fields are final and there are no setters. Therefore, returning the object itself is safe. However, if getSongs() returns the original array, its elements could be changed outside the Playlist class, breaking encapsulation. Returning a new array protects the original array while keeping references to the same Song objects.

### Why is the link between Playlist and Song an aggregation?

A song can exist independently of a playlist. Moreover, the same Song object can belong to multiple playlists at the same time. Removing a song from one playlist does not remove it from another playlist. Therefore, this relationship is aggregation, not composition.

### What bug did I encounter and how did I fix it?

In the early version of the program, add() from Playlist iterated through 100 elements regardless of the actual array capacity. This could cause an IndexOutOfBoundsException. The corrected version iterates only through the occupied slots using count. It also checks whether the playlist is full and increases count after successfully adding a song.

## AI Usage

ChatGPT was used for structuring Git commits, reviewing the code, suggesting corrections to toString(), add(), remove().