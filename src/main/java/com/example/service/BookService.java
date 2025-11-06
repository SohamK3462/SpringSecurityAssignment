package com.example.service;

import com.example.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private static List<Book> books = new ArrayList<>();
    private static Long idCounter = 1L;

    public List<Book> getAllBooks() { return books; }

    public Book getBook(Long id) { return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null); }

    public Book addBook(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book updated) {
        Book book = getBook(id);
        if (book != null) {
            book.setTitle(updated.getTitle());
            book.setAuthor(updated.getAuthor());
            book.setIsbn(updated.getIsbn());
            book.setAvailable(updated.isAvailable());
        }
        return book;
    }

    public void deleteBook(Long id) { books.removeIf(b -> b.getId().equals(id)); }

    public List<Book> searchByAuthor(String author) {
        return books.stream().filter(b -> b.getAuthor().equalsIgnoreCase(author)).toList();
    }

    public List<Book> filterByPrice(double price) {
        return books.stream().filter(b -> b.getPrice() <= price).toList();
    }
}
