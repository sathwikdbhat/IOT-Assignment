public class MissingNumber {
    public static int findMissing(int[] nums, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return expectedSum - actualSum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = 6; 
        System.out.println("The missing number is: " + findMissing(arr, n));
    }
}