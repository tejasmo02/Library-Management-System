import model.*;
import pattern.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        LibraryInventory inventory = new LibraryInventory();
        LendingService lendingService = new LendingService();

        Book book1 = BookFactory.createBook("123", "Clean Code", "Robert Martin", 2008);
        inventory.addBook(book1);

        Patron patron = new Patron("P1", "Tejas");

        lendingService.checkout(book1, patron);

        RecommendationStrategy strategy = new HistoryBasedRecommendation();
        System.out.println("Recommendations: " +
                strategy.recommend(patron).size());

        ReservationService reservationService = new ReservationService();
        reservationService.reserve(new PatronObserver(patron));

        lendingService.returnBook(book1);
        reservationService.notifyAvailability(book1.getTitle());
    }
}
