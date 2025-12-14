package pattern;

import model.Patron;

public class PatronObserver implements Observer {
    private Patron patron;

    public PatronObserver(Patron patron) {
        this.patron = patron;
    }

    @Override
    public void notify(String message) {
        System.out.println("Notification for " + patron.getName() + ": " + message);
    }
}
