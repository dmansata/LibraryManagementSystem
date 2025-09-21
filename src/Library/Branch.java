package Library;

public class Branch {
    private final String branchId;
    private final String address;

    public Branch(String branchId, String address) {
        this.branchId = branchId;
        this.address = address;
    }

    public String getBranchId() { return branchId; }
    public String getAddress() { return address; }
}
