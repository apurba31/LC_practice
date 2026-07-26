package com.dsa.practice.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeStrings {
/**
 * Encode/decode a list of strings to a single string.
 * Brute force approach: Use a delimiter to separate the strings. For example, we can use a special character (like '\n') that is not present in any of the strings. However, this approach may fail if the strings themselves contain the delimiter.
 * A better approach is to encode the length of each string before the string itself. This way, we can accurately decode the strings without worrying about delimiters.
 * Space Complexity: O(n) where n is the total number of characters in all strings.
 * Time Complexity: O(n) for both encoding and decoding, where n is the total number
 * of characters in all strings.
 * Optimized approach: Use a length prefix to encode each string. For example, for the string "hello", we can encode it as "5#hello", where "5" is the length of the string and "#" is a delimiter. This way, we can accurately decode the strings without worrying about delimiters.
 * To that end, we can use a StringBuilder to build the encoded string and a loop to decode it.
 * Time Complexity: O(n) for both encoding and decoding, where n is the total number of characters in all strings.
 * Space Complexity: O(n) where n is the total number of characters in all strings.
 */
public String encode(List<String> strs) {
        
        if(strs.size()==0 ){
            return Character.toString((char)258);
        }
        String separate = Character.toString((char)257);
        StringBuilder sb = new StringBuilder();
        for(String s:strs){
            sb.append(s);
            sb.append(separate);
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
        
    }

    // Decodes a single string to a list of strings.
    public List<String> decode(String s) {
        
        if(s.equals(Character.toString((char)258))){
            return new ArrayList();
        }
        
       String separate = Character.toString((char)257);
        
         return Arrays.asList(s.split(separate, -1));
    }

    public static void main(String[] args) {
        EncodeDecodeStrings solution = new EncodeDecodeStrings();
        List<String> input = Arrays.asList("hello", "world", "this", "is", "a", "test");
        String encoded = solution.encode(input);
        System.out.println("Encoded string: " + encoded);
        List<String> decoded = solution.decode(encoded);
        System.out.println("Decoded list: " + decoded);
    }
}
