import java.util.Scanner;
import java.util.Locale;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to Bayt Al Hekma Library Management System");

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addItem();
                case 2 -> registerMember();
                case 3 -> library.displayItems();
                case 4 -> library.displayMembers();
                case 5 -> borrowItem();
                case 6 -> returnItem();
                case 0 -> {
                    running = false;
                    System.out.println("Thank you for using Bayt Al Hekma Library. Goodbye!");
                }
                default -> System.out.println("Unknown menu option. Please choose a number from 0 to 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    private static void addItem() {
        System.out.println("\nChoose item type: 1. Book  2. Magazine  3. DVD");
        int type = readInt("Item type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type. No item was added.");
            return;
        }

        int id = readPositiveInt("Catalogue ID: ");
        String title = readNonBlank("Title: ");

        try {
            LibraryItem item;
            if (type == 1) {
                String author = readNonBlank("Author: ");
                item = new Book(id, title, author);
            } else if (type == 2) {
                int issue = readPositiveInt("Issue number: ");
                item = new Magazine(id, title, issue);
            } else {
                int duration = readPositiveInt("Duration in minutes: ");
                item = new DVD(id, title, duration);
            }

            if (library.addItem(item)) {
                System.out.println("Item added successfully: " + item.getSummary());
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid item: " + exception.getMessage());
        }
    }

    private static void registerMember() {
        System.out.println("\nChoose member type: 1. Student  2. Teacher");
        int type = readInt("Member type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid member type. No member was registered.");
            return;
        }

        int id = readPositiveInt("Membership ID: ");
        String name = readNonBlank("Member name: ");

        try {
            Member member;
            if (type == 1) {
                int grade = readIntInRange("Grade (1-12): ", 1, 12);
                member = new Student(id, name, grade);
            } else {
                String department = readNonBlank("Department: ");
                member = new Teacher(id, name, department);
            }

            if (library.registerMember(member)) {
                System.out.println("Member registered successfully: " + member.getSummary());
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid member: " + exception.getMessage());
        }
    }

    private static void borrowItem() {
        int memberId = readPositiveInt("Member ID: ");
        int itemId = readPositiveInt("Item ID: ");
        library.borrowItem(memberId, itemId);
    }

    private static void returnItem() {
        int memberId = readPositiveInt("Member ID: ");
        int itemId = readPositiveInt("Item ID: ");
        int daysLate = readNonNegativeInt("Whole days late: ");
        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf(Locale.US, "Late fee: EGP %.2f%n", fee);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number. Letters and decimals are not accepted here.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Please enter a number greater than 0.");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) return value;
            System.out.println("Please enter 0 or a positive number.");
        }
    }

    private static int readIntInRange(String prompt, int minimum, int maximum) {
        while (true) {
            int value = readInt(prompt);
            if (value >= minimum && value <= maximum) return value;
            System.out.println("Please enter a value from " + minimum + " to " + maximum + ".");
        }
    }

    private static String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be blank.");
        }
    }
}
