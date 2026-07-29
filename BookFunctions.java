import java.util.ArrayList;

public final class BookFunctions {
    
    public static Book addBook() {
        UserInterface.printTitle("ADD BOOK");
        
        String title = InputValidation.inputTitle("Enter Book Title: ");
        String author = InputValidation.inputAuthorName("Enter Author Name: ");
        int publicationYear = InputValidation.inputPublicationYear("Enter Publication Year: ");
        
        return new Book(title, author, publicationYear);
    }

    public static void displayAllBooks(ArrayList<Book> books) {
        if (books.isEmpty()) {
            UserInterface.displayEmptyMessage();
            return;
        }
        UserInterface.printTitle("LIBRARY BOOKS");
        UserInterface.displayBooksTable(books);
    }

    public static void searchBook(ArrayList<Book> books) {
        if (books.isEmpty()) {
            UserInterface.displayEmptyMessage();
            return;
        }
        
        UserInterface.printTitle("BOOK SEARCH");
        String title = InputValidation.inputTitle("Enter Book Title to Search: ");
        
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found!\n");
                UserInterface.displayBookDetails(book);
                return;
            }
        }
        System.out.println("\nBook not found!");
    }
}