package org.example.librarymanagementsystemjavafx.Core;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private String genre;
    private boolean availability;

    public Book(String title, String author, String genre, boolean availability, String isbn) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = availability;
        this.isbn = isbn;
    }

    public Book(String title, String author, String genre, boolean availability) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = availability;
        this.isbn = null;
    }

    public Book(String title, String author, String genre, String isbn) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = true;
        this.isbn = isbn;
    }

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.availability = true;
        this.isbn = null;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isAvailable() {
        return availability;
    }

    public String getAvailability() {
        return availability ? "Yes" : "No";
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
}

