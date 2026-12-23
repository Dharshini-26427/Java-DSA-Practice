
import java.util.*;

public class TopKFrequentElements {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;

        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num,
                    frequency.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq =
                new PriorityQueue<>((a, b) ->
                        frequency.get(a) - frequency.get(b));

        for (int num : frequency.keySet()) {
            pq.offer(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        Collections.reverse(result);

        System.out.println(result);
    }
}
