package com.dsa.practice.arrays;

import java.util.HashMap;
import java.util.Map;

class LongestSubStringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
     if (s == null || s.length() == 0) {
            return 0;
        }

        int maxLength = 0;
        int left = 0;
        // Map stores: Character -> its most recent index in the string
        Map<Character, Integer> map = new HashMap<>();

     for(int right = 0; right < s.length(); right++){
        char currentChar = s.charAt(right);
        if(map.containsKey(currentChar)){
            left = Math.max(left, map.get(currentChar) + 1);
        }

        map.put(currentChar, right);
        maxLength = Math.max(maxLength, right - left + 1);
    }
    return maxLength;
    }

    public void methods(){
        String s = "abcabcbb";
        int right, left = 0;
        for(right = 0; right < s.length(); right++){
            char[] chars = s.toCharArray();
            char currentChar = s.charAt(right);
            Map<Character, Integer> map = new HashMap<>();
            map.put('a',1);
            map.put('b', 2);
            map.put('c', 3);
            map.put('d', 4);

            for(Map.Entry<Character, Integer> entry : map.entrySet()){
                System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            }

            for(Character key : map.keySet()){
                System.out.println("Key: " + key + ", Value: " + map.get(key));
            }

            for(int score : map.values()){
                System.out.println("Value: " + score);
            }
        }
    }

    public static void main(String[] args) {
        LongestSubStringWithoutRepeatingCharacters solution = new LongestSubStringWithoutRepeatingCharacters();
        String input = "abcabcbb";
        int result = solution.lengthOfLongestSubstring(input);
        System.out.println("Length of the longest substring without repeating characters: " + result);
    }
}