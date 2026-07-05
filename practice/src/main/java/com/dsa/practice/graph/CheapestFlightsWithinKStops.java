package com.dsa.practice.graph;

import java.util.Arrays;

public class CheapestFlightsWithinKStops {
/**
 * Brute force approach for cheapest flights within K stops problem: O(N^2) time and O(N) space
 * 1. Create a graph representation of the flights where each city is a node and each flight is an edge with a weight (cost).
 * 2. Use a modified Dijkstra's algorithm or BFS to find the cheapest flight from the source city to the destination city with at most K stops.
 * 3. Keep track of the number of stops made and the total cost incurred during the traversal.
 * 4. If the destination city is reached within K stops, update the minimum cost if the current cost is lower than the previously recorded minimum cost.
 * 5. Return the minimum cost found or -1 if no such route exists within K stops.
 * 6. Time Complexity: O(N^2) where N is the number of flights. This is because we may need to explore all possible flights and stops to find the cheapest route.
 * Optimized approach using Bellman-Ford algorithm: O(K * E) time and O(N) space
 * 1. Create a graph representation of the flights where each city is a node and each flight is an edge with a weight (cost).
 * 2. Use the Bellman-Ford algorithm to find the cheapest flight from the source city to the destination city with at most K stops.
 * 3. Initialize a distance array to keep track of the minimum cost to reach each city, and set the distance to the source city as 0.
 * 4. Iterate K times, updating the distance array based on the cheapest flights available.
 * 5. Return the minimum cost to reach the destination city or -1 if no such route exists within K stops.
 * Time Complexity: O(K * E) where K is the number of stops and E is the number of flights.
 */
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] costs = new int[n];
        Arrays.fill(costs, Integer.MAX_VALUE);
        costs[src] = 0;

        for( int i =0; i <=k; i++){
            int[] temp = costs.clone(); // Create a temporary array to store the updated costs for this iteration
            for(int[] flight : flights) {
                int u = flight[0], v = flight[1], w = flight[2];
                if(costs[u] == Integer.MAX_VALUE) continue; // If the source city is unreachable, skip this flight
                if(temp[v] > costs[u] + w) {
                    temp[v] = costs[u] + w;
                }
            }
            costs = temp; // Update the costs array with the new values after considering all flights for this iteration
        }

        return costs[dst] == Integer.MAX_VALUE ? -1 : costs[dst]; // Return the minimum cost to reach the destination city or -1 if unreachable
    }

    public static void main(String[] args) {
        CheapestFlightsWithinKStops solution = new CheapestFlightsWithinKStops();
        int n = 3;
        int[][] flights = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        int src = 0;
        int dst = 2;
        int k = 1;
        int result = solution.findCheapestPrice(n, flights, src, dst, k);
        System.out.println("Cheapest price: " + result); // Output: Cheapest price: 200
    }
}
