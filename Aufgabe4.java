import java.util.Scanner;

public class Aufgabe4 {
    private static boolean isValidPassword(String password) {
        if (password.length() < 12) return false;
        boolean gross = false;
        boolean zahl = false;
        boolean klein = false;
        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) >= 'a' && password.charAt(i) <= 'z') klein = true;
            if (password.charAt(i) >= 'A' && password.charAt(i) <= 'Z') gross = true;
            if (password.charAt(i) >= '0' && password.charAt(i) <= '9') zahl = true;
            if (password.charAt(i) < '0' || (password.charAt(i) > '9' && password.charAt(i) < 'A') || (password.charAt(i) > 'Z' && password.charAt(i) < 'a') || password.charAt(i) > 'z')
                return false;
        }
        if (gross == false || klein == false || zahl == false) return false;
        else return true;
    }

    private static double calculateEntropy(String password) {
        int L = password.length();
        int N = 0;
        boolean gross = false;
        boolean zahl = false;
        boolean klein = false;
        for (int i = 0; i < password.length(); i++) {
            if (password.charAt(i) >= 'a' && password.charAt(i) <= 'z') klein = true;
            if (password.charAt(i) >= 'A' && password.charAt(i) <= 'Z') gross = true;
            if (password.charAt(i) >= '0' && password.charAt(i) <= '9') zahl = true;
        }
        if (gross == false && klein == false && zahl == true) N = 10;
        if ((gross == true || klein == true) && zahl == false) N = 26;
        if ((gross == true || klein == true) && zahl == true) N = 36;
        if (gross == true && klein == true && zahl == false) N = 52;
        if (gross == true && klein == true && zahl == true) N = 62;
        double E = L * (Math.log10(N) / Math.log10(2));
        return E;
    }

    public static void main(String[] args) {
        System.out.println("Enter a password with at least 12 characters containing uppercase letters, lowercase letters and numbers:");
        Scanner input = new Scanner(System.in);
        String password = input.nextLine();
        double e = calculateEntropy(password);
        while (isValidPassword(password) == false) {
            System.out.println("Invalid password! Try again!: ");
            password = input.nextLine();
        }
        if (isValidPassword(password) == true) {
            System.out.println("Your password is: " + password);
            System.out.println("Entropy of the password: " + e);
            System.out.print("-> The password is: ");
            if (e < 60) System.out.println("weak");
            if (e >= 60 && e < 120) System.out.println("strong");
            if (e >= 120) System.out.println("very strong");
            isValidPassword(password);
        }

        assert (isValidPassword("") == false);
        assert (isValidPassword("BuchstabenAberKeineZiffer") == false);
        assert (isValidPassword("123456789123456789") == false);
        assert (isValidPassword("Passwort12") == false);
        assert (isValidPassword("Passwort1234") == true);
        assert (isValidPassword("passwort1234") == false);
        assert (isValidPassword("Passwort#1234") == false);
        assert (isValidPassword("PasswortKannAuchSehrLangSein123") == true);

        assert (Double.isNaN(calculateEntropy("")) == true);
        assert (calculateEntropy("BuchstabenAberKeineZiffer") == 142.5109929535273);
        assert (calculateEntropy("123456789123456789") == 59.79470570797252);
        assert (calculateEntropy("Passwort12") == 59.54196310386875);
        assert (calculateEntropy("Passwort1234") == 71.45035572464249);
        assert (calculateEntropy("passwort1234") == 62.039100017307746);
        assert (calculateEntropy("PasswortKannAuchSehrLangSein123") == 184.58008562199313);

    }
}
