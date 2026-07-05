package com.dsa.practice.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class NetworkDelayTime {

    /**
     * Brute Force Approach: O(N^3) time and O(N^2) space
     * 1. For each node, perform a Depth-First Search (DFS) to
     * find the shortest path to all other nodes.
     * 2. Keep track of the visited nodes to avoid cycles and update
     * the shortest path length when a node is reached.
     * Optimized Approach using Dijkstra's Algorithm: O(E log N) time and O
     * (N) space
     * 1. Use a priority queue to perform Dijkstra's algorithm starting from
     * the source node.
     * 2. Initialize the distance to the source node as 0 and all other nodes
     * as infinity.
     * 3. While the priority queue is not empty, extract the node with the
     * smallest distance and update the distances to its neighbors.
     * 4. If a neighbor's distance is updated, add it to the priority queue
     * 5. Continue until all nodes have been processed or the priority queue is empty.
     * Time Complexity: O(E log N) where E is the number of edges and N
     * is the number of nodes. This is because each edge is processed once and the priority queue operations take logarithmic time.
     */

    public int networkDelayTime(int[][] times, int n, int k) {
        // Create a graph representation using an adjacency list
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for( int[] edge : times) {
            graph.computeIfAbsent(edge[0], key -> new ArrayList<>()).add(new int[]{edge[1], edge[2]});
        }

        // Use a priority queue to perform Dijkstra's algorithm
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{k, 0}); // Start from the source node with distance 0

        //Initialize distances to all nodes as infinity
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0; // Distance to the source node is 0 

        while(!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentNode = current[0];
            int currentDist = current[1];

            // If we have already found a shorter path to the current node, skip processing
            if(currentDist > dist[currentNode]) {
                continue;
            }

            //Update distances to neighbors
            if(graph.containsKey(currentNode)) {
                for( int[] neighbor : graph.get(currentNode)) {
                    int nextNode = neighbor[0];
                    int nextDist = currentDist + neighbor[1];
                    if ( nextDist < dist[nextNode]) {
                        dist[nextNode] = nextDist;
                        pq.offer(new int[]{nextNode, nextDist});
                    }

                }
            }

        }
        int maxDist = Arrays.stream(dist).skip(1).max().getAsInt();
        return maxDist == Integer.MAX_VALUE ? -1 : maxDist;
    }

    public static void main(String[] args) {
        NetworkDelayTime networkDelayTime = new NetworkDelayTime();
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int n = 4;
        int k = 2;
        int result = networkDelayTime.networkDelayTime(times, n, k);
        System.out.println("Network Delay Time: " + result); // Output: 2
    }

}
