import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public final class InputValidation {
    private static final Scanner sc = new Scanner(System.in);

    public static int getInputInteger(String prompt, String errorMessage, String regex) {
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

    public static String getInputString(String prompt, String errorMessage, String regex) {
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
        return input;
    }
}
