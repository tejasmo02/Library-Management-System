package service;

import model.Book;

import java.util.*;
import java.util.logging.Logger;

public class LibraryInventory {
    private static final Logger logger = Logger.getLogger(LibraryInventory.class.getName());
    private Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
        logger.info("Book added: " + book.getTitle());
    }

    public Book searchByISBN(String isbn) {
        return books.get(isbn);
    }

    public List<Book> searchByAuthor(String author) {
        return books.values().stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }
}
