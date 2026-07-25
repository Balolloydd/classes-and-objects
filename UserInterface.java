import java.util.ArrayList;

public final class UserInterface {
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

    public static void displayBooksTable(ArrayList<Book> books) {
        int[] longestLengths = getLengthLineElements(books);

        System.out.println("\n" + "=".repeat(longestLengths[0] + longestLengths[1] + longestLengths[2] + 22));
        System.out.printf("|   %-" + (longestLengths[0]) + "s   |", "TITLE");
        System.out.printf("|   %-" + (longestLengths[1]) + "s   |", "AUTHOR");
        System.out.printf("|   %-" + (longestLengths[2]) + "s   |\n", "YEAR");

        for (Book book : books) {
            System.out.printf("|   %-" + (longestLengths[0]) + "s   |", book.getTitle());
            System.out.printf("|   %-" + (longestLengths[1]) + "s   |", book.getAuthor());
            System.out.printf("|   %-" + (longestLengths[2]) + "d   |\n", book.getPublicationYear());
        }

        System.out.println("=".repeat(longestLengths[0] + longestLengths[1] + longestLengths[2] + 22) + "\n");
    }

    public static void displayBookDetails(Book book) {
        System.out.printf("Title: %s\n", book.getTitle());
        System.out.printf("Author: %s\n", book.getAuthor());
        System.out.printf("Publication Year: %d\n", book.getPublicationYear());
    }

    // Helper method to get the length of the longest title, longest author, and longest publication year
    private static int[] getLengthLineElements (ArrayList<Book> books) {
        int longestTitle = 5, longestAuthor = 6, longestYear = 4;
                
        for (Book book : books) {
            int titleLength = book.getTitle().length();
            int authorLength = book.getAuthor().length();
            int yearLength = String.valueOf(book.getPublicationYear()).length();

            if (titleLength > longestTitle) {
                longestTitle = titleLength;
            }
            if (authorLength > longestAuthor) {
                longestAuthor = authorLength;
            }
            if (yearLength > longestYear) {
                longestYear = yearLength;
            }
        }
        return new int[] {longestTitle, longestAuthor, longestYear};
    }
}
