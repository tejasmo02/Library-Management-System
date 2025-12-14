package pattern;

import model.Patron;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private List<Observer> observers = new ArrayList<>();

    public void reserve(Observer observer) {
        observers.add(observer);
    }

    public void notifyAvailability(String bookTitle) {
        for (Observer o : observers) {
            o.notify("Book available: " + bookTitle);
        }
        observers.clear();
    }
}
