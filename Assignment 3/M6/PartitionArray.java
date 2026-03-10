import java.util.Arrays;
public class PartitionArray {
    public static void partition(int[] nums) {
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                int temp = nums[i];
                nums[i] = nums[left];
                nums[left] = temp;
                
                left++;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {4, -3, 2, -5, 5, -1, -2, 8};
        partition(arr);
        System.out.println("Partitioned Array: " + Arrays.toString(arr));
    }
}