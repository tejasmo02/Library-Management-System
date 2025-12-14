package model;

import java.util.ArrayList;
import java.util.List;

public class Patron extends User {

    private List<Book> borrowingHistory = new ArrayList<>();

    public Patron(String id, String name) {
        super(id, name);
    }

    public void addToHistory(Book book) {
        borrowingHistory.add(book);
    }

    public List<Book> getBorrowingHistory() {
        return borrowingHistory;
    }
}
