package com.library.controller;

import com.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LibraryController — Spring MVC REST Controller
 *
 * Demonstrates:
 *  - @RestController      : marks class as REST controller (no view resolution)
 *  - @GetMapping          : maps HTTP GET requests
 *  - @PostMapping         : maps HTTP POST requests
 *  - @PathVariable        : extracts values from URI path segments
 *  - @RequestParam        : extracts query parameters from the URL
 *  - @RequestBody         : deserializes JSON request body into a Java object
 */
@RestController
public class LibraryController {

    // ---------------------------------------------------------------
    // In-memory list to store books added via POST /addbook
    // ---------------------------------------------------------------
    private final List<Book> bookStore = new ArrayList<>();

    // Pre-loaded sample book catalogue for /books and /books/{id}
    private final List<String> catalogue = Arrays.asList(
            "The Great Gatsby",
            "To Kill a Mockingbird",
            "1984",
            "Pride and Prejudice",
            "The Alchemist"
    );

    // ---------------------------------------------------------------
    // Task 2 — GET /welcome  →  returns a welcome String
    // ---------------------------------------------------------------
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System! Explore thousands of books.";
    }

    // ---------------------------------------------------------------
    // Task 3 — GET /count  →  returns total book count as int
    // ---------------------------------------------------------------
    @GetMapping("/count")
    public int totalBooks() {
        return catalogue.size();
    }

    // ---------------------------------------------------------------
    // Task 4 — GET /price  →  returns a sample book price as double
    // ---------------------------------------------------------------
    @GetMapping("/price")
    public double samplePrice() {
        return 299.99;
    }

    // ---------------------------------------------------------------
    // Task 5 — GET /books  →  returns list of book titles
    // ---------------------------------------------------------------
    @GetMapping("/books")
    public List<String> getAllBooks() {
        return catalogue;
    }

    // ---------------------------------------------------------------
    // Task 6 — GET /books/{id}  →  returns book details by @PathVariable
    // ---------------------------------------------------------------
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        if (id < 1 || id > catalogue.size()) {
            return "Book not found for ID: " + id +
                   ". Valid range: 1 to " + catalogue.size();
        }
        String title = catalogue.get(id - 1);
        return "Book ID: " + id + " | Title: " + title;
    }

    // ---------------------------------------------------------------
    // Task 7 — GET /search?title=xyz  →  accepts @RequestParam
    // ---------------------------------------------------------------
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        boolean found = catalogue.stream()
                .anyMatch(t -> t.equalsIgnoreCase(title));
        if (found) {
            return "Search Result: \"" + title + "\" is available in our library!";
        }
        return "Search Result: \"" + title + "\" was not found in the catalogue.";
    }

    // ---------------------------------------------------------------
    // Task 8 — GET /author/{name}  →  formatted message with author name
    // ---------------------------------------------------------------
    @GetMapping("/author/{name}")
    public String getByAuthor(@PathVariable String name) {
        return "Showing books by author: " + name +
               ". Browse our collection for more titles by this author.";
    }

    // ---------------------------------------------------------------
    // Task 9 — POST /addbook  →  accepts Book JSON via @RequestBody
    // ---------------------------------------------------------------
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookStore.add(book);
        return "Book added successfully! Title: \"" + book.getTitle() +
               "\" | Total books in store: " + bookStore.size();
    }

    // ---------------------------------------------------------------
    // Task 10 — GET /viewbooks  →  returns all added Book objects
    // ---------------------------------------------------------------
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        if (bookStore.isEmpty()) {
            return new ArrayList<>();   // Returns empty JSON array []
        }
        return bookStore;
    }
}
