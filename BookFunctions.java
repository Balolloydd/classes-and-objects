import java.util.ArrayList;

public final class BookFunctions {
    
    public static Book addBook() {
        String title = InputValidation.getInputString("Enter Book Title: ", "Invalid input! Please Try Again.", "^$");
        String author = InputValidation.getInputString("Enter Book Author: ", "Invalid input! Please Try Again.", "^$");
        int publicationYear = InputValidation.getInputInteger("Enter Publication Year: ", "Invalid input! Please Try Again.", "^$");
        
        return new Book(title, author, publicationYear);
    }

    public static void displayAllBooks(ArrayList<Book> books) {
        System.out.println("\nAll Books in the Library:\n");
        UserInterface.displayBooksTable(books);
    }

    public static void searchBook(ArrayList<Book> books) {
        String title = InputValidation.getInputString("Enter Book Title to Search: ", "Invalid input! Please Try Again.", "^$");

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found!\n");
                UserInterface.displayBookDetails(book);
                return;
            }
        }
        System.out.println("\nBook not found!\n");
    }
}
