# Assignment 2. Playlist

## What the program does
This is the core of a music app with three classes: Artist, Song and Playlist.
A song belongs to one artist and counts how many times it was played and liked.
A playlist keeps songs in a fixed order, and one song can be in several playlists.
Bad input is stored as an unknown value, so the program does not crash.

![Class diagram](docs/classes.png)

## How to compile and run
    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

![Main output](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

## Questions
**Why may getArtist() return the object itself, while getSongs() must return a new array?**
getArtist() can return the Artist object because Artist
is immutable. Its fields cannot be changed after creation.

**Why is the link between Playlist and Song an aggregation?**
getSongs() returns a new array because an external
reference to the internal array would allow callers
to change the playlist's contents directly.

**One bug I met and how I fixed it**

A possible bug in likeRate() was integer division.
For example, 1 like divided by 2 plays would return 0
instead of 0.5.

I prevented this by casting likes to double:
`return (double) likes / plays;`

This makes the method return the correct decimal value.

## AI use
I used ChatGPT to help understand the assignment,
prepare Java implementations and plan tests.
