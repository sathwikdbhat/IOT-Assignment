public class FirstLastOccurrence {
    public static int findBound(int[] nums, int target, boolean isFirst) {
        int low = 0, high = nums.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                result = mid;
                if (isFirst) high = mid - 1;
                else low = mid + 1;
            } 
            else if (nums[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int first = findBound(nums, target, true);
        int last = findBound(nums, target, false);
        System.out.println("Range: [" + first + ", " + last + "]");
    }
}