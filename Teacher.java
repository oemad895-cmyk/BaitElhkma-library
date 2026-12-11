public class Teacher extends Member {
    private final String department;

    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        this.department = department.trim();
    }

    public String getDepartment() { return department; }
    @Override public String getTypeName() { return "Teacher"; }
    @Override public int getBorrowingLimit() { return 5; }
    @Override public String getExtraDetail() { return "Department: " + department; }
}
