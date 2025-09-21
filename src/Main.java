import Library.BookCopy;
import Library.Branch;
import Library.Library;
import Loan.Loan;
import Member.Patron;

import java.util.List;

import Book.Book;
import Book.bookStatus;
import recommendation.RecentBooksStrategy;
import recommendation.RecommendationEngineImpl;


public class Main {
    public static void main(String[] args) {
        
        Library library = new Library();
        Branch branch1 = new Branch("B1", "123 Main Street");
        library.addBranch(branch1);

        Book book1 = new Book("Clean Code", "Robert C. Martin", "ISBN-001", 2008);
        Book book2 = new Book("Domain-Driven Design", "Eric Evans", "ISBN-002", 2003);
        Book book3 = new Book("Refactoring", "Martin Fowler", "ISBN-003", 1999);
        Book book4 = new Book("Design Patterns", "Gamma et al.", "ISBN-004", 1994);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);

        
        BookCopy copy1 = new BookCopy("C001", "ISBN-001", "B1");
        library.addBookCopy(copy1);

        
        Patron patron = new Patron("P001", "Alice", "alice@example.com");
        library.registerMember(patron);

        
        Loan loan = library.lendBook("ISBN-001", "P001");
        if (loan != null) {
            System.out.println("Book borrowed successfully!");
            loan.displayLoanInfo();
        } else {
            System.out.println("Borrowing failed.");
        }

        
        System.out.println("Copy status after lending:");
        copy1.displayCopy();

        
        library.receiveBook(loan.getLoanId());
        copy1.setStatus(bookStatus.AVAILABLE); 

        
        System.out.println("Copy status after return:");
        copy1.displayCopy();

        boolean removed = library.removeBook("ISBN-004"); 
        System.out.println("Removed ISBN-004 from catalog: " + removed);

        RecommendationEngineImpl recEngine = RecommendationEngineImpl.getInstance();
        recEngine.setStrategy(new RecentBooksStrategy(3)); // recommend last 3 books

        List<Book> recs = recEngine.recommendbooks(library, patron);
        System.out.println("Recommendations for Patron " + patron.getPatronId() + ":");
        for (Book b : recs) {
            b.displayInfo();
        }

    }
}
