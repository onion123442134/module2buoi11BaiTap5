import java.util.LinkedList;
import java.util.Queue;

public class PalindromeChecker {
    public static boolean isPalindrome(String str) {
        str = str.replaceAll("\\s+", "").toLowerCase();

        Queue<Character> queue = new LinkedList<>();

        for (char c : str.toCharArray()) {
            queue.add(c);
        }

        int i = 0, j = str.length() - 1;
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        String input = "Able was I ere I saw Elba";

        if (isPalindrome(input)) {
            System.out.println("\"" + input + "\" là chuỗi Palindrome.");
        } else {
            System.out.println("\"" + input + "\" không phải là chuỗi Palindrome.");
        }
    }
}
