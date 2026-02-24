package com.in28minutes.firstjavaproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class FlimTest {
    public static void main(String[] args) {
        ArrayList<Film> filmList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        filmList.add(new Film("Ek Main Aur Ekk Tu", 183));
        filmList.add(new Film("Road to Perdition", 117));
        filmList.add(new Film("The Truth about Cats and Dogs", 93));
        filmList.add(new Film("Enigma", 114));
        filmList.add(new Film("Valentine's Night", 145));
        filmList.add(new Film("Ghost", 170));

        System.out.println("List of Films and Their Length:");
        for (Film film : filmList) {
            System.out.println(film);
        }

        Film longestFilm = findLongestFilm(filmList);
        Film shortestFilm = findShortestFilm(filmList);

        System.out.println("\nLongest film is " + longestFilm.getTitle() + " at " + longestFilm.getLength() + " minutes");
        System.out.println("Shortest film is " + shortestFilm.getTitle() + " at " + shortestFilm.getLength() + " minutes");

        System.out.println("\nFilms sorted by title:");
        Collections.sort(filmList, Comparator.comparing(Film::getTitle));
        for (Film film : filmList) {
            System.out.println(film);
        }

        System.out.println("\nFilms sorted by length:");
        Collections.sort(filmList, Comparator.comparingInt(Film::getLength));
        for (Film film : filmList) {
            System.out.println(film);
        }

        scanner.close();
    }

    public static Film findLongestFilm(ArrayList<Film> filmList) {
        Film longestFilm = filmList.get(0);
        for (Film film : filmList) {
            if (film.getLength() > longestFilm.getLength()) {
                longestFilm = film;
            }
        }
        return longestFilm;
    }

    public static Film findShortestFilm(ArrayList<Film> filmList) {
        Film shortestFilm = filmList.get(0);
        for (Film film : filmList) {
            if (film.getLength() < shortestFilm.getLength()) {
                shortestFilm = film;
            }
        }
        return shortestFilm;
    }
}


