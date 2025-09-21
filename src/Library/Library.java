package Library;
import Book.Book;
import Book.bookStatus;
import Member.Patron;
import Loan.Loan;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Branch> branches = new ArrayList<>();
    private List<Book> books = new ArrayList<>();    
    private List<Patron> members = new ArrayList<>();
    private Inventory inventory = new Inventory();

   
    public void addBranch(Branch branch) {
        if (branch != null) {
            branches.add(branch);
        }
    }
    public void addBook(Book book) {
        if (book != null) {
            books.add(book);
        }
    }

    public boolean removeBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                books.remove(b);
                return true;
            }
        }
        return false;
    }

    public List<Book> getBooks() {
        return books;
    }
    
    public void registerMember(Patron patron) {
        if (patron != null) {
            members.add(patron);
        }
    }

    
    public void addBookCopy(BookCopy copy) {
        if (copy != null) {
            inventory.addCopy(copy);
        }
    }

    
    public Loan lendBook(String isbn, String patronId) {
        BookCopy copy = inventory.findAvailableCopy(isbn);
        if (copy == null) {
            System.out.println("No available copy for ISBN: " + isbn);
            return null;
        }

        
        copy.setStatus(bookStatus.BORROWED);

        
        Patron patron = null;
        for (Patron p : members) {
            if (p.getPatronId().equals(patronId)) {
                patron = p;
                break;
            }
        }

        if (patron == null) {
            System.out.println("Patron not found: " + patronId);
            return null;
        }

        
        Loan loan = patron.borrowCopy(copy.getCopyId());
        return loan;
    }

    
    public void receiveBook(String loanId) {
        System.out.println("Book received for Loan ID: " + loanId);
        
    }

   
    public Inventory getInventory() {
        return inventory;
    }
}
