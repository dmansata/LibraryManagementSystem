package recommendation;

import java.util.ArrayList;
import java.util.List;

import Book.Book;
import Library.Library;
import Member.Patron;

public class RecentBooksStrategy implements RecommendationStrategy {
    private int numBooks;



    public RecentBooksStrategy(int numBooks){
        this.numBooks = numBooks;
    }

     @Override
    public List<Book> recommend(Library library, Patron patron) {
        List<Book> all = library.getBooks();
        List<Book> result = new ArrayList<>();

        if(all == null || all.size() == 0){
            return result;
        }

        int count = 0;
        for(int i = all.size() - 1 ; i >= 0 && count < numBooks; i--){
            result.add(all.get(i));
            count++;
        }
        return result;


    }

}
