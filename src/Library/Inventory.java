package Library;
import Book.bookStatus;
import java.util.*;

public class Inventory {
    
    private Map<String, List<BookCopy>> inventoryMap = new HashMap<>();

    
    public void addCopy(BookCopy copy) {
        if (copy == null) return;

        List<BookCopy> copies = inventoryMap.get(copy.getIsbn());
        if (copies == null) {
            copies = new ArrayList<>();
            inventoryMap.put(copy.getIsbn(), copies);
        }
        copies.add(copy);
    }

    
    public boolean removeCopy(String copyId) {
        for (Map.Entry<String, List<BookCopy>> entry : inventoryMap.entrySet()) {
            List<BookCopy> copies = entry.getValue();

            Iterator<BookCopy> it = copies.iterator();
            while (it.hasNext()) {
                BookCopy copy = it.next();
                if (copy.getCopyId().equals(copyId)) {
                    it.remove();
                    return true;
                }
            }
        }
        return false;
    }

    
    public BookCopy findAvailableCopy(String isbn) {
        List<BookCopy> copies = inventoryMap.get(isbn);
        if (copies == null) return null;

        for (BookCopy copy : copies) {
            if (copy.getStatus() == bookStatus.AVAILABLE) {
                return copy;
            }
        }
        return null;
    }

    
    public boolean transferCopy(String copyId, String toBranchId) {
        for (Map.Entry<String, List<BookCopy>> entry : inventoryMap.entrySet()) {
            List<BookCopy> copies = entry.getValue();

            for (BookCopy copy : copies) {
                if (copy.getCopyId().equals(copyId)) {
                    copy.setBranchId(toBranchId);
                    copy.setStatus(bookStatus.AVAILABLE);
                    return true;
                }
            }
        }
        return false;
    }
}
