package com.library.model;

/**
 * Book model representing a library book.
 * Used as request body in POST /addbook and returned in GET /viewbooks.
 */
public class Book {

    private int id;
    private String title;
    private String author;
    private String genre;
    private double price;

    // Default Constructor (required for JSON deserialization)
    public Book() {}

    // Parameterized Constructor
    public Book(int id, String title, String author, String genre, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Book{id=" + id + ", title='" + title + "', author='" + author +
               "', genre='" + genre + "', price=" + price + "}";
    }
}
