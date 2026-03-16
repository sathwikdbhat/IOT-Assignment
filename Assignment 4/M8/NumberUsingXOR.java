/*
Given a non-empty array of integers nums, every element appears twice except for one.
Find that single one.
*/

class XOR {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}

public class NumberUsingXOR {
    public static void main(String[] args) {
        XOR solver = new XOR();
        int[] case1 = {2, 2, 1};
        int[] case2 = {4, 1, 2, 1, 2};
        int[] case3 = {1};
        System.out.println("Input: [2, 2, 1] | Output: " + solver.singleNumber(case1));
        System.out.println("Input: [4, 1, 2, 1, 2] | Output: " + solver.singleNumber(case2));
        System.out.println("Input: [1] | Output: " + solver.singleNumber(case3));
    }
}