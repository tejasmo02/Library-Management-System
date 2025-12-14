package service;

import model.Book;
import model.Patron;

import java.util.logging.Logger;

public class LendingService {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());

    public boolean checkout(Book book, Patron patron) {
        if (!book.isAvailable()) return false;

        book.setAvailable(false);
        patron.addToHistory(book);
        logger.info("Book checked out: " + book.getTitle());
        return true;
    }

    public void returnBook(Book book) {
        book.setAvailable(true);
        logger.info("Book returned: " + book.getTitle());
    }
}
