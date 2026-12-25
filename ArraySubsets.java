
import java.util.ArrayList;
import java.util.List;

public class ArraySubsets {

    static void generateSubsets(
            int[] arr, int index, List<Integer> current) {

        if (index == arr.length) {
            System.out.println(current);
            return;
        }

        // Include current element
        current.add(arr[index]);
        generateSubsets(arr, index + 1, current);

        // Backtrack: remove current element
        current.remove(current.size() - 1);

        // Exclude current element
        generateSubsets(arr, index + 1, current);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        generateSubsets(arr, 0, new ArrayList<>());
    }
}
