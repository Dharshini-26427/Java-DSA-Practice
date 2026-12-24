
import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    public static void main(String[] args) {

        String str = "abcabcbb";

        Set<Character> seen = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            while (seen.contains(str.charAt(right))) {
                seen.remove(str.charAt(left));
                left++;
            }

            seen.add(str.charAt(right));

            maxLength = Math.max(maxLength, right - left + 1);
        }

        System.out.println("Longest substring length: " + maxLength);
    }
}
