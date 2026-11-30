import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PasswordValidator {

    public static void main(String[] args) {
        String password = readFirstLine();
        boolean ok = true;

        if (password.length() < 8 || password.length() > 16) {
            System.out.println("LEN");
            ok = false;
        }
        if (!hasUpper(password)) {
            System.out.println("UPPER");
            ok = false;
        }
        if (!hasDigit(password)) {
            System.out.println("DIGIT");
            ok = false;
        }
        if (!hasOnlyAllowed(password)) {
            System.out.println("CHAR");
            ok = false;
        }
        if (ok) {
            System.out.println("OK");
        }
    }

    private static String readFirstLine() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String line = reader.readLine();
            return line == null ? "" : line;
        } catch (IOException e) {
            return "";
        }
    }

    private static boolean hasUpper(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                return true;
            }
        }
        return false;
    }

    private static boolean hasDigit(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                return true;
            }
        }
        return false;
    }

    private static boolean hasOnlyAllowed(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean allowed = (c >= 'A' && c <= 'Z')
                    || (c >= 'a' && c <= 'z')
                    || (c >= '0' && c <= '9');
            if (!allowed) {
                return false;
            }
        }
        return true;
    }
}