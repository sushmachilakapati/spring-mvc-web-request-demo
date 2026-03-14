package com.example.library.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.library.model.Book;
import com.example.library.service.BookService;

@RestController
public class LibraryController {

    @Autowired
    private BookService bookService;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library";
    }

    @GetMapping("/count")
    public int count() {
        return 100;
    }

    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Spring Boot", "Java", "Microservices", "Database");
    }

    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id) {
        return "Book Details for ID: " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by: " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookService.addBook(book);
        return "Book Added Successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookService.getAllBooks();
    }
}