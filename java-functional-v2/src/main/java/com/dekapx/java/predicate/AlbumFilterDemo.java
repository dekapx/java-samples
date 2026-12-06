package com.dekapx.java.predicate;

import com.dekapx.java.predicate.model.Album;
import com.dekapx.java.predicate.model.Genre;

import java.util.List;
import java.util.function.Predicate;

import static com.dekapx.java.predicate.model.Genre.HIP_HOP;
import static com.dekapx.java.predicate.model.Genre.JAZZ;
import static com.dekapx.java.predicate.model.Genre.METAL;
import static com.dekapx.java.predicate.model.Genre.POP;
import static com.dekapx.java.predicate.model.Genre.ROCK;

public class AlbumFilterDemo {
    public static void main(String[] args) {
        List<Album> albums = getAlbums();

        List<String> filteredAlbums = filteredAlbums(albums);
        filteredAlbums.forEach(System.out::println);
    }

    private static Predicate<Album> genreFilter(Genre genre) {
        return album -> album.genre() == genre;
    }

    private static Predicate<Album> releaseYearFilter(int year) {
        return album -> album.releaseYear() >= year;
    }

    private static List<String> filteredAlbums(List<Album> albums) {
        return albums.stream()
                .filter(genreFilter(ROCK))
                .filter(releaseYearFilter(1978))
                .map(Album::title)
                .toList();
    }

    private static List<Album> getAlbums() {
        return List.of(
                new Album("Thriller", "Michael Jackson", POP, 1982),
                new Album("Back in Black", "AC/DC", ROCK, 1980),
                new Album("Kind of Blue", "Miles Davis", JAZZ, 1959),
                new Album("Illmatic", "Nas", HIP_HOP, 1994),
                new Album("Master of Puppets", "Metallica", METAL, 1986),
                new Album("The Dark Side of the Moon", "Pink Floyd", ROCK, 1973),
                new Album("Rumours", "Fleetwood Mac", ROCK, 1977),
                new Album("The Wall", "Pink Floyd", ROCK, 1979),
                new Album("The Eminem Show", "Eminem", HIP_HOP, 2002)
        );
    }
}
