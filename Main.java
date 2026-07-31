import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        UserInterface.printTitle("LIBRARY MANAGEMENT SYSTEM");

        boolean running = true;
        ArrayList<Book> books = new ArrayList<>();

        while (running) {
            UserInterface.menu();
            int choice = InputValidation.inputInteger("Enter Choice: ", "Invalid Input! Please Try Again.", "^[1-4]$");

            switch (choice) {
                case 1:
                    Book newBook = BookFunctions.addBook(books);
                    books.add(newBook);
                    System.out.println("Book added successfully!");
                    break;
                case 2:
                    BookFunctions.displayAllBooks(books);
                    break;
                case 3:
                    BookFunctions.searchBook(books);
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid Input! Please try again.");
            }
        }

        InputValidation.closeScanner();
    }
}