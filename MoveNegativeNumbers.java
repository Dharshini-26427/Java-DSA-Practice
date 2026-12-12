
import java.util.Arrays;

public class MoveNegativeNumbers {
    public static void main(String[] args) {
        int[] arr = {2, -4, 7, -1, 5, -3};

        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;
                index++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
