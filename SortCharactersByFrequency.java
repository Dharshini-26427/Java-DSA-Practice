
import java.util.*;

public class SortCharactersByFrequency {
    public static void main(String[] args) {

        String str = "tree";

        Map<Character, Integer> frequency = new HashMap<>();

        for (char ch : str.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a, b) -> {
            return frequency.get(b) - frequency.get(a);
        });

        pq.addAll(frequency.keySet());

        StringBuilder result = new StringBuilder();

        while (!pq.isEmpty()) {
            char ch = pq.poll();

            for (int i = 0; i < frequency.get(ch); i++) {
                result.append(ch);
            }
        }

        System.out.println(result);
    }
}
