public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private int borrowerMemberId;

    public LibraryItem(int catalogueId, String title) {
        if (catalogueId <= 0) throw new IllegalArgumentException("Catalogue ID must be positive.");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be blank.");
        this.catalogueId = catalogueId;
        this.title = title.trim();
        this.borrowerMemberId = 0;
    }

    public int getCatalogueId() { return catalogueId; }
    public String getTitle() { return title; }
    public int getBorrowerMemberId() { return borrowerMemberId; }
    public boolean isAvailable() { return borrowerMemberId == 0; }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) return false;
        borrowerMemberId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerMemberId != memberId) return false;
        borrowerMemberId = 0;
        return true;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) throw new IllegalArgumentException("Late days cannot be negative.");
        return daysLate * getDailyLateFee();
    }

    public String getSummary() {
        String availability = isAvailable() ? "Available" : "Borrowed by member ID: " + borrowerMemberId;
        return getTypeName() + " | ID: " + catalogueId + " | Title: " + title
                + " | " + getExtraDetail() + " | " + availability;
    }

    public abstract String getTypeName();
    public abstract double getDailyLateFee();
    public abstract String getExtraDetail();
}
