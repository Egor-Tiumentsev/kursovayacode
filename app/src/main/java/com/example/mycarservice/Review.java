package com.example.mycarservice;

public class Review {
    private String author;
    private float rating;
    private String text;
    private String date;
    private int photoResId;

    public Review(String author, float rating, String text, String date, int photoResId) {
        this.author = author;
        this.rating = rating;
        this.text = text;
        this.date = date;
        this.photoResId = photoResId;
    }

    // Геттеры
    public String getAuthor() { return author; }
    public float getRating() { return rating; }
    public String getText() { return text; }
    public String getDate() { return date; }
    public int getPhotoResId() { return photoResId; }
    public boolean hasPhoto() { return photoResId != 0; }
}