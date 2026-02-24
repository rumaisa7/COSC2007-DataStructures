package com.in28minutes.firstjavaproject;

import java.util.Objects;

public class Film {
    private String title;  
    private int length;    

    public Film(String title, int length) {
        this.title = title;
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
	public String toString() {
        return "Film: " + title + " and Film Length: " + length;
    }

    @Override
	public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Film film = (Film) obj;
        return Objects.equals(title, film.title);
    }
}

