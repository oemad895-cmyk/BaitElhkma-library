public class DVD extends LibraryItem {
    private final int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title);
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration must be greater than 0.");
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }
    @Override public String getTypeName() { return "DVD"; }
    @Override public double getDailyLateFee() { return 1.00; }
    @Override public String getExtraDetail() { return "Duration: " + durationMinutes + " minutes"; }
}
