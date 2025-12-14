package pattern;

import model.Book;
import model.Patron;

import java.util.List;

public class HistoryBasedRecommendation implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Patron patron) {
        return patron.getBorrowingHistory();
    }
}
