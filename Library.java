public class Library {
    private static final int MAX_RECORDS = 10;
    private final LibraryItem[] items = new LibraryItem[MAX_RECORDS];
    private final Member[] members = new Member[MAX_RECORDS];
    private int itemCount;
    private int memberCount;

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot add an empty item.");
            return false;
        }
        if (itemCount >= items.length) {
            System.out.println("The item catalogue is full. No item was added.");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("An item with this catalogue ID already exists.");
            return false;
        }
        items[itemCount++] = item;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot register an empty member.");
            return false;
        }
        if (memberCount >= members.length) {
            System.out.println("The member register is full. No member was added.");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("A member with this membership ID already exists.");
            return false;
        }
        members[memberCount++] = member;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) return items[i];
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) return members[i];
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member ID " + memberId + " was not found.");
            return false;
        }
        if (item == null) {
            System.out.println("Item ID " + itemId + " was not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("This item is already borrowed by member ID " + item.getBorrowerMemberId() + ".");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println(member.getTypeName() + " borrowing limit reached (" + member.getBorrowingLimit() + ").");
            return false;
        }

        // Both checks have passed. Update the item and member together.
        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            System.out.println("Borrowing completed successfully.");
            return true;
        }
        System.out.println("Borrowing could not be completed. No records were changed.");
        return false;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        if (daysLate < 0) {
            System.out.println("Late days cannot be negative.");
            return -1;
        }
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Member ID " + memberId + " was not found.");
            return -1;
        }
        if (item == null) {
            System.out.println("Item ID " + itemId + " was not found.");
            return -1;
        }
        if (item.getBorrowerMemberId() != memberId) {
            System.out.println("This member does not currently hold this item. No records were changed.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            System.out.println("Item returned successfully.");
            return fee;
        }
        System.out.println("Return could not be completed. No records were changed.");
        return -1;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items have been added yet.");
            return;
        }
        System.out.println("\n--- Library Items ---");
        for (int i = 0; i < itemCount; i++) System.out.println(items[i].getSummary());
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members have been registered yet.");
            return;
        }
        System.out.println("\n--- Library Members ---");
        for (int i = 0; i < memberCount; i++) System.out.println(members[i].getSummary());
    }
}
