
import java.util.*;

public class NextGreaterElement {
    public static void main(String[] args) {

        int[] arr = {4, 5, 2, 10};
        int n = arr.length;

        int[] result = new int[n];
        Arrays.fill(result, -1);

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty()
                    && arr[i] > arr[stack.peek()]) {

                int index = stack.pop();
                result[index] = arr[i];
            }

            stack.push(i);
        }

        System.out.println(Arrays.toString(result));
    }
}
