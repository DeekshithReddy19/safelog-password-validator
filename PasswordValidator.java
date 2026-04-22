import java.util.Scanner;

public class PasswordValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("   SafeLog - Employee Portal Login   ");
        
        System.out.println("Password Rules:");
        System.out.println("  - At least 8 characters long");
        System.out.println("  - At least one UPPERCASE letter");
        System.out.println("  - At least one digit (0-9)");
        
        boolean passwordAccepted = false;

        while (!passwordAccepted) {

            System.out.print("Enter your password: ");
            String password = sc.nextLine().trim();

            
            String feedback = checkPassword(password);

            if (feedback.equals("OK")) {
                System.out.println("\nPassword accepted! Welcome to the portal.");
                passwordAccepted = true;
            } else {
                System.out.println("\n Password rejected:");
                System.out.println("   " + feedback);
                System.out.println("Please try again.\n");
            }
        }

        sc.close();
    }

    static String checkPassword(String password) {
        if (password.length() < 8) {
            return "Too short. Password must be at least 8 characters.";
        }
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }

           
            if (hasUpper && hasDigit) {
                break;
            }
        }
        
        if (!hasUpper && !hasDigit) {
            return "Missing an uppercase letter and a digit.";
        }
        if (!hasUpper) {
            return "Missing an uppercase letter (e.g. A, B, C).";
        }
        if (!hasDigit) {
            return "Missing a digit (e.g. 1, 2, 3).";
        }
        return "OK";
    }
}
