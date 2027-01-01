
import java.util.*;

public class LetterCombinations {

    static String[] letters = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    static void generate(String digits, int index,
                         String current) {

        if (index == digits.length()) {
            System.out.println(current);
            return;
        }

        String choices = letters[digits.charAt(index) - '0'];

        for (char ch : choices.toCharArray()) {
            generate(digits, index + 1, current + ch);
        }
    }

    public static void main(String[] args) {
        String digits = "23";

        if (digits.isEmpty()) {
            System.out.println("No combinations");
            return;
        }

        generate(digits, 0, "");
    }
}
