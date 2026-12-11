public class Magazine extends LibraryItem {
    private final int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title);
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be greater than 0.");
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }
    @Override public String getTypeName() { return "Magazine"; }
    @Override public double getDailyLateFee() { return 0.25; }
    @Override public String getExtraDetail() { return "Issue: " + issueNumber; }
}
