package com.dsa.practice.arrays;

public class PermutationInString {
/**
 * Brute force approach: Generate all permutations of the first string and check if any of them is a substring of the second string. This can be done using backtracking to generate permutations. However, this approach is not efficient for longer strings due to the factorial time complexity of generating permutations.
 * Time Complexity: O(n! * m) where n is the length of the first string and m is the length of the second string.
 * Space Complexity: O(n) for storing the
 * permutations.
 * Optimized approach: Use a sliding window and character count. We can maintain a count of
 * characters in the first string and a count of characters in the current window of the second string. If the counts match, then we have found a permutation.
 * Time Complexity: O(n + m) where n is the length of the first string and m is the length of the second string.
 * Space Complexity: O(1) since the character count can be stored in a fixed-size array of length 26 (for lowercase letters).
 */
public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Map = new int[26];
        int[] s2Map = new int[26];
        
        // Initialize frequency maps for s1 and the first window of s2
        for (int i = 0; i < s1.length(); i++) {
            s1Map[s1.charAt(i) - 'a']++;
            s2Map[s2.charAt(i) - 'a']++;
        }

        // Slide the window through s2 and compare the maps
        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (matches(s1Map, s2Map)) {
                return true;
            }
            s2Map[s2.charAt(i + s1.length()) - 'a']++; // Add new character to the window
            s2Map[s2.charAt(i) - 'a']--; // Remove old character from the window
        }

        // Check the last window
        return matches(s1Map, s2Map);
    }

    // Helper function to compare two frequency maps
    private boolean matches(int[] s1Map, int[] s2Map) {
        for (int i = 0; i < 26; i++) {
            if (s1Map[i] != s2Map[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        PermutationInString solution = new PermutationInString();
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean result = solution.checkInclusion(s1, s2);
        System.out.println("Does s2 contain a permutation of s1? " + result);
    }
}
