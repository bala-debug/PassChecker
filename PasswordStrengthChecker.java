import java.util.*;

 class PasswordStrengthChecker {

    public static String checkStrength(String password) {
        int length = password.length();
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        int score = 0;
        if (length >= 8) score++;
        if (hasUpper && hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        if (score <= 1) return "Weak Password";
        else if (score == 2 || score == 3) return "Medium Password";
        else return "Strong Password";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==== Password Strength Checker ====");
        System.out.print("Enter your password: ");
        String password = sc.nextLine();
        System.out.println("Strength: " + checkStrength(password));
    }
}