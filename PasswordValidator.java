import java.util.Scanner;

public class PasswordValidator {

    static boolean lengthCheck(String pwd) {
        return pwd.length() >= 8;
    }

    static boolean uppercaseCheck(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {
            if (Character.isUpperCase(pwd.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    static boolean digitCheck(String pwd) {
        for (int i = 0; i < pwd.length(); i++) {
            if (Character.isDigit(pwd.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    static boolean validateAndReport(String pwd) {
        boolean passed = true;

        if (!lengthCheck(pwd)) {
            System.out.println("  [FAIL] Too short. Minimum length is 8 characters.");
            passed = false;
        }

        if (!uppercaseCheck(pwd)) {
            System.out.println("  [FAIL] Missing an uppercase letter (A-Z).");
            passed = false;
        }

        if (!digitCheck(pwd)) {
            System.out.println("  [FAIL] Missing a digit (0-9).");
            passed = false;
        }

        return passed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        boolean isValid = false;

        System.out.println("==============================");
        System.out.println("   SafeLog Password Validator  ");
        System.out.println("==============================");
        System.out.println("Policy: min 8 chars, 1 uppercase, 1 digit");
        System.out.println();

        while (!isValid) {
            System.out.print("Enter a password: ");
            password = scanner.nextLine();

            System.out.println("Checking password...");
            isValid = validateAndReport(password);

            if (isValid) {
                System.out.println("  [OK] Password accepted. Welcome to the portal.");
            } else {
                System.out.println("  Please try again.\n");
            }
        }

        scanner.close();
    }
}
