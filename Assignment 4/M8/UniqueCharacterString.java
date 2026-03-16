/*
Given a string s, find the first non-repeating character in it and return its index. 
If it does not exist, return -1.
*/

class FindUniqueCharacter {
    public int firstUniqChar(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }
}

public class UniqueCharacterString {
    public static void main(String[] args) {
        FindUniqueCharacter solver = new FindUniqueCharacter();
        String s1 = "leetcode";
        String s2 = "loveleetcode";
        String s3 = "aabb";
        System.out.println("Input: " + s1 + " | Index: " + solver.firstUniqChar(s1));
        System.out.println("Input: " + s2 + " | Index: " + solver.firstUniqChar(s2));
        System.out.println("Input: " + s3 + " | Index: " + solver.firstUniqChar(s3));
    }
}