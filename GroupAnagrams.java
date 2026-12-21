
import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {

        String[] words = {
            "eat", "tea", "tan", "ate", "nat", "bat"
        };

        Map<String, List<String>> groups = new LinkedHashMap<>();

        for (String word : words) {

            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars);

            groups.putIfAbsent(key, new ArrayList<>());
            groups.get(key).add(word);
        }

        for (List<String> group : groups.values()) {
            System.out.println(group);
        }
    }
}
