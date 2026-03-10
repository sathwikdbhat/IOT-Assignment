public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 7, 3, 0};
        int n = arr.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        System.out.println("Sum of range [1, 3]: " + query(prefix, 1, 3)); 
        System.out.println("Sum of range [0, 2]: " + query(prefix, 0, 2));
    }
    public static int query(int[] prefix, int L, int R) {
        return prefix[R + 1] - prefix[L];
    }
}