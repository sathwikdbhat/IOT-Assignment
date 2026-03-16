// Given a positive integer n, write a function that returns the number of set bits in its binary representation (also known as the Hamming weight).

class Bits {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}

public class NumberOfBits {
    public static void main(String[] args) {
        Bits solver = new Bits();

        int testCase1 = 11; 
        int testCase2 = 128;
        int testCase3 = 2147483647;

        System.out.println("Input: 11 | Output: " + solver.hammingWeight(testCase1));
        System.out.println("Input: 128 | Output: " + solver.hammingWeight(testCase2));
        System.out.println("Input: 2147483647 | Output: " + solver.hammingWeight(testCase3));
    }
}