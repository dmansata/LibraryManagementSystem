package Loan;

import java.util.Date;

public class Loan {
    private String loanId;
    private String copyId;
    private String patronId;
    private Date checkoutDate;   // when loan was created

    public Loan(String loanId, String copyId, String patronId) {
        this.loanId = loanId;
        this.copyId = copyId;
        this.patronId = patronId;
        this.checkoutDate = new Date(); // set to "now"
    }

    public String getLoanId() {
        return loanId;
    }

    public String getCopyId() {
        return copyId;
    }

    public String getPatronId() {
        return patronId;
    }

    public Date getCheckoutDate() {
        return checkoutDate;
    }

    public void displayLoanInfo() {
        System.out.println("Loan ID: " + loanId +
                ", Copy ID: " + copyId +
                ", Patron ID: " + patronId +
                ", Checkout: " + checkoutDate);
    }
}
