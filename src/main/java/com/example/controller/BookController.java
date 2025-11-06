package com.example.controller;

import com.example.model.Book;
import com.example.service.BookService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping("/public")
    public List<Book> publicBooks() { return bookService.getAllBooks(); }

    @GetMapping
    @PreAuthorize("hasRole('STUDENT')")
    public List<Book> allBooks() { return bookService.getAllBooks(); }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT')")
    public Book getBook(@PathVariable Long id) { return bookService.getBook(id); }

    @PostMapping
    @PreAuthorize("hasRole('LIBRARIAN')")
    public Book addBook(@RequestBody Book book) { return bookService.addBook(book); }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('LIBRARIAN')")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) { return bookService.updateBook(id, book); }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteBook(@PathVariable Long id) { bookService.deleteBook(id); }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String author) { return bookService.searchByAuthor(author); }
}
