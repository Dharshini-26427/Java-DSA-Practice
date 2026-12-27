
public class JumpGame {
    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 1, 4};

        int farthest = 0;
        boolean canReach = true;

        for (int i = 0; i < arr.length; i++) {

            if (i > farthest) {
                canReach = false;
                break;
            }

            farthest = Math.max(farthest, i + arr[i]);

            if (farthest >= arr.length - 1) {
                break;
            }
        }

        System.out.println("Can reach last index: " + canReach);
    }
}
