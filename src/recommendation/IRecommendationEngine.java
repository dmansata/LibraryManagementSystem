package recommendation;

import Book.Book;
import Member.Patron;
import java.util.List;

public interface IRecommendationEngine {
    List<Book> recommend(Patron patron);
}
