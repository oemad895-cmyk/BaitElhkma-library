public class Student extends Member {
    private final int grade;

    public Student(int membershipId, String name, int grade) {
        super(membershipId, name);
        if (grade < 1 || grade > 12) throw new IllegalArgumentException("Grade must be from 1 to 12.");
        this.grade = grade;
    }

    public int getGrade() { return grade; }
    @Override public String getTypeName() { return "Student"; }
    @Override public int getBorrowingLimit() { return 3; }
    @Override public String getExtraDetail() { return "Grade: " + grade; }
}
