public abstract class Member {
    private final int membershipId;
    private final String name;
    private int borrowedCount;

    public Member(int membershipId, String name) {
        if (membershipId <= 0) throw new IllegalArgumentException("Membership ID must be positive.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank.");
        this.membershipId = membershipId;
        this.name = name.trim();
        this.borrowedCount = 0;
    }

    public int getMembershipId() { return membershipId; }
    public String getName() { return name; }
    public int getBorrowedCount() { return borrowedCount; }
    public abstract String getTypeName();
    public abstract int getBorrowingLimit();
    public String getExtraDetail() { return ""; }

    public boolean canBorrow() { return borrowedCount < getBorrowingLimit(); }

    public void addBorrowed() {
        if (canBorrow()) borrowedCount++;
    }

    public void removeBorrowed() {
        if (borrowedCount > 0) borrowedCount--;
    }

    public String getSummary() {
        String extra = getExtraDetail();
        return getTypeName() + " | ID: " + membershipId + " | Name: " + name
                + (extra.isEmpty() ? "" : " | " + extra)
                + " | Items held: " + borrowedCount + "/" + getBorrowingLimit();
    }
}
