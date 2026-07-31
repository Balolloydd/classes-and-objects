import java.time.Year;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public final class InputValidation {
    private static final Scanner sc = new Scanner(System.in);

    public static int inputInteger(String prompt, String errorMessage, String regex) {
        Pattern pattern = Pattern.compile(regex);
        boolean isValidInput = false;
        String input = "";

        while (!isValidInput) {
            System.out.print(prompt);
            input = sc.nextLine();
            
            Matcher matcher = pattern.matcher(input);
            if (matcher.matches()) {
                isValidInput = true;
            } else {
                System.out.println(errorMessage);
            }
        }
        return Integer.parseInt(input);
    }

    public static String inputTitle(String prompt) {
        boolean isValidInput = false;
        String input = "";

        while (!isValidInput) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            
            if (input.matches("^[a-zA-Z0-9].*$")) {
                isValidInput = true;
            } else {
                System.out.println("Invalid Input! Please Enter a Valid Title.");
            }
        } 
        return input;
    }

    public static String inputAuthorName(String prompt) {
        boolean isValidInput = false;
        String input = "";

        while (!isValidInput) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            
            if (input.matches("^[a-zA-Z0-9]([\\-\\s\\.\\']*[a-zA-Z0-9]*)*$")) {
                isValidInput = true;
            } else {
                System.out.println("Invalid Input! Please Enter a Valid Author Name.");
            }
        }
        return input;
    }

    public static int inputPublicationYear(String prompt) {
        int currentYear = Year.now().getValue();
        boolean isValidInput = false;
        String input = "";

        while (!isValidInput) {
            System.out.print(prompt);
            input = sc.nextLine();
            
            if (input.matches("^[1-9][0-9]{0,3}$") && Integer.parseInt(input) <= currentYear) {
                isValidInput = true;
            } else {
                System.out.println("Invalid Input! Please Enter a Valid Year.");
            }
        }
        return Integer.parseInt(input);
    }

    // Helper method to close scanner once program finishes
    protected static void closeScanner() {
        sc.close();
    }
}