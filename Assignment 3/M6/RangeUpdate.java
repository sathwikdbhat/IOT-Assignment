import java.util.Arrays;
public class RangeUpdate {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 40};
        int n = arr.length;
        int[] D = new int[n + 1];
        D[0] = arr[0];
        for (int i = 1; i < n; i++) 
            D[i] = arr[i] - arr[i-1];
        update(D, 0, 1, 10);
        update(D, 1, 3, 5);
        int[] res = new int[n];
        res[0] = D[0];
        for (int i = 1; i < n; i++) {
            res[i] = res[i-1] + D[i];
        }
        System.out.println("Final Array: " + Arrays.toString(res));
    }
    public static void update(int[] D, int L, int R, int val) {
        D[L] += val;
        if (R + 1 < D.length) D[R + 1] -= val;
    }
}