import java.util.HashSet;

public class UserInterface {
    public static void printTitle(String title) {
        System.out.println("\n" + "=".repeat(title.length() + 6));
        System.out.println(" ".repeat(3) + title + " ".repeat(3));
        System.out.println("=".repeat(title.length() + 6) + "\n");
    }

    public static void menu() {
        printTitle("MENU OPTIONS");
        System.out.println("Please select an option:\n");

        System.out.println("1. Add a Book");
        System.out.println("2. Display All Books");
        System.out.println("3. Search for a Book");
        System.out.println("4. Exit\n");
    }

    public static void displayBookDetailsTable(HashSet<Book> books) {
        for (Book book : books) {
            System.out.printf("%-30s %-30s %-20d\n", book.getTitle(), book.getAuthor(), book.getPublicationYear());
        }
    }
}
