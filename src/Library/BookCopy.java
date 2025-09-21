package Library;

import Book.bookStatus;

public class BookCopy {
    private String copyId;
    private String isbn;
    private String branchId;
    private bookStatus status;

    public BookCopy(String copyId, String isbn, String branchId) {
        this.copyId = copyId;
        this.isbn = isbn;
        this.branchId = branchId;
        this.status = bookStatus.AVAILABLE;
    }

    public String getCopyId() {
        return copyId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public bookStatus getStatus() {
        return status;
    }

    public void setStatus(bookStatus status) {
        this.status = status;
    }

    public void displayCopy() {
        System.out.println("Copy ID: " + copyId +
                ", ISBN: " + isbn +
                ", Branch: " + branchId +
                ", Status: " + status);
    }
}
