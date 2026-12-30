
import java.util.*;

public class ValidParenthesesCheck {

    public static void main(String[] args) {

        String str = "({[]})";

        Deque<Character> stack = new ArrayDeque<>();
        boolean valid = true;

        for (char ch : str.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {

                if (stack.isEmpty()) {
                    valid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {

                    valid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            valid = false;
        }

        System.out.println("Valid parentheses: " + valid);
    }
}
