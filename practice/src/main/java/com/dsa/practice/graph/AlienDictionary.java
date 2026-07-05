package com.dsa.practice.graph;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlienDictionary {
    /**
     * Alien Dictionary Problem: Given a list of words from an alien language, we need to determine the order of characters in that language. The problem can be solved using topological sorting on a directed graph constructed from the given words.
     * Brute Force Approach: O(N^2) time and O(N) space
     * 1. Compare adjacent words in the list to determine the order of characters.
     * 2. Create a directed graph where each character is a node and an edge from
     * character A to character B indicates that A comes before B in the alien language.
     * 3. Perform a topological sort on the graph to determine the order of characters.
     * Optimized Approach using Kahn's Algorithm: O(V + E) time and O
     * (N) space
     * 1. Create a directed graph and an in-degree array for each character.
     * 2. For each pair of adjacent words, determine the first differing character and create
     * an edge in the graph and update the in-degree of the destination character.
     * 3. Use a queue to perform Kahn's algorithm for topological sorting.
     * 4. If the topological sort includes all characters, return the order; otherwise, return an empty string indicating that it's not possible to determine the order.
     * Time Complexity: O(V + E) where V is the number of unique characters and
     * E is the number of edges in the graph. This is because we need to process each character and each edge in the graph during the topological sort.
     * 
     */
    public Map<Character, List<Character>> reversedList = new HashMap<>();
    public Map<Character, Boolean> seen = new HashMap<>();
    public StringBuilder result = new StringBuilder();
    

     public String alienOrder(String[] words) {
        // Implementation of the alienOrder method goes here
        return "";
    }

}
