package assign_8_2;

public class PalindromeChecker {

    public boolean isPalindrome(String str) {

        str = str.toLowerCase();
        str = str.replaceAll("[^a-z0-9]", "");

        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        return str.equals(reverse);
    }
}