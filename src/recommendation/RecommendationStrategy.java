package recommendation;

import java.util.List;

import Book.Book;
import Library.Library;
import Member.Patron;

public interface RecommendationStrategy {
    List<Book> recommend(Library library, Patron patron);

}
