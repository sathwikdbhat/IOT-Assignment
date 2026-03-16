// Given two strings s and t, return true if t is an anagram of s, and false otherwise.

class Anagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] charCounts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            charCounts[s.charAt(i) - 'a']++;
            charCounts[t.charAt(i) - 'a']--;
        }
        for (int count : charCounts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}

public class ValidAnagram {
    public static void main(String[] args) {
        Anagram solver = new Anagram();
        String s1 = "anagram", t1 = "nagaram";
        String s2 = "rat", t2 = "car";
        System.out.println("Input: s = \"" + s1 + "\", t = \"" + t1 + "\"");
        System.out.println("Output: " + solver.isAnagram(s1, t1));
        System.out.println("\nInput: s = \"" + s2 + "\", t = \"" + t2 + "\"");
        System.out.println("Output: " + solver.isAnagram(s2, t2));
    }
}