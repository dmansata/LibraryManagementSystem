    package Member;

    import Loan.Loan;

    import java.util.ArrayList;
    import java.util.List;

    public class Patron {
        private final String patronId;
        private final String name;
        private final String email;
        private final List<Loan> loans = new ArrayList<>();

        public Patron(String patronId, String name, String email) {
            this.patronId = patronId;
            this.name = name;
            this.email = email;
        }

        public String getPatronId() { return patronId; }

        public void displayInfo() {
            System.out.println("Patron: " + name + " (" + patronId + "), email: " + email);
        }

        public Loan borrowCopy(String copyId) {
            Loan loan = new Loan("LN-12345", copyId, patronId);
            loans.add(loan);
            return loan;
        }

        public void returnCopy(String loanId) {
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getLoanId().equals(loanId)) {
                loans.remove(i); 
                break;           
            }
        }
    }
    }
