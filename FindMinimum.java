
public class FindMinimum {
    public static void main(String[] args) {
        int[] arr = {35, 12, 48, 7, 25};

        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("Smallest element: " + smallest);
    }
}
