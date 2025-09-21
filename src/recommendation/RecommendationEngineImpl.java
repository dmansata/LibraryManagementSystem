package recommendation;

import java.util.Collections;
import java.util.List;

import Book.Book;
import Library.Library;
import Member.Patron;

public class RecommendationEngineImpl  {
    public static RecommendationEngineImpl instance;
    private RecommendationStrategy strategy;

    private RecommendationEngineImpl() {
        this.strategy = new RecentBooksStrategy(3);

    }

    public static RecommendationEngineImpl getInstance() {
        if (instance == null) {
            instance = new RecommendationEngineImpl();
        }
        return instance;
    }

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }
    

    public List<Book> recommendbooks(Library library , Patron patron) {
        if (strategy == null) {
            return Collections.emptyList();
        }
        return strategy.recommend(library, patron);
    }

}
