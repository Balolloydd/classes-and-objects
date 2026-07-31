import java.util.ArrayList;

public final class BookFunctions {
    
    public static Book addBook(ArrayList<Book> books) {
        UserInterface.printTitle("ADD BOOK");
        
        boolean isValidBook;
        String title, author;
        int publicationYear;

        do {
            isValidBook = true;
            
            title = InputValidation.inputTitle("Enter Book Title: ");
            author = InputValidation.inputAuthorName("Enter Author Name: ");
            publicationYear = InputValidation.inputPublicationYear("Enter Publication Year: ");
            
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author)) {
                    System.out.println("The book is already in the library! Input another book.");
                    isValidBook = false;
                    break;
                }
            }
        } while (!isValidBook);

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
        
        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("\nBook Found!");
                UserInterface.displayBookDetails(book);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("\nBook not found!");
        }
    }
}