package com.example.afinal.model;


public class Movie {
    private String title;
    private int poster;

    public Movie(String title, int poster) {
        this.title = title;
        this.poster = poster;
    }

    public String getTitle() {
        return title;
    }

    public int getPoster() {
        return poster;
    }
}