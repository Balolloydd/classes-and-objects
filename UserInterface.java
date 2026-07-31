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

        System.out.println("-".repeat(longestLengths[0] + longestLengths[1] + longestLengths[2] + 16));

        System.out.printf("| TITLE" + " ".repeat(longestLengths[0] - 2));
        System.out.printf("| AUTHOR" + " ".repeat(longestLengths[1] - 3));
        System.out.printf("| YEAR" + " ".repeat(longestLengths[2] - 1) + "|\n");

        System.out.println("-".repeat(longestLengths[0] + longestLengths[1] + longestLengths[2] + 16));

        for (Book book : books) {
            String title = book.getTitle();
            String author = book.getAuthor();
            int publicationYear = book.getPublicationYear();

            System.out.printf("| " + title + " ".repeat(longestLengths[0] - title.length() + 3));
            System.out.printf("| " + author + " ".repeat(longestLengths[1] - author.length() + 3));
            System.out.printf("| " + publicationYear + " ".repeat(longestLengths[2] - String.valueOf(publicationYear).length() + 3) + "|\n");
        }

        System.out.println("-".repeat(longestLengths[0] + longestLengths[1] + longestLengths[2] + 16));
    }

    public static void displayBookDetails(Book book) {
        UserInterface.printTitle("BOOK DETAILS");

        System.out.printf("Title: %s\n", book.getTitle());
        System.out.printf("Author: %s\n", book.getAuthor());
        System.out.printf("Publication Year: %d\n", book.getPublicationYear());
    }

    // Helper method to display message if the list of books is empty
    public static void displayEmptyMessage() {
        System.out.println("Error! No Books Found! Add Books First.");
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