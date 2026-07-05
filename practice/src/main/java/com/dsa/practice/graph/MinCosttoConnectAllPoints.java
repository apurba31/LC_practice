package com.dsa.practice.graph;

import java.util.PriorityQueue;

public class MinCosttoConnectAllPoints {
    /**
     * Brute Force Approach: O(N^2 log N) time and O(N^2) space
     * 1. Create a list of all possible edges between the points, along with their costs (Manhattan distance).
     * 2. Sort the edges based on their costs.
     * 3. Use a union-find data structure to keep track of connected components.
     * 4. Iterate through the sorted edges and add them to the minimum spanning tree (MST) if they connect two different components.
     * 5. Stop when we have added N-1 edges to the MST.
     * Optimized Approach using Prim's Algorithm: O(N^2) time and O(N) space
     * 1. Start with an arbitrary point and add it to the MST.
     * 2. Use a priority queue to keep track of the minimum cost edge that connects a point in the MST to a point outside the MST.
     * 3. While there are still points outside the MST, extract the minimum cost edge from the priority queue and add it to the MST.
     * 4. Update the priority queue with new edges that connect points in the MST to points outside the MST.
     * Time Complexity: O(N^2) where N is the number of points. This is because we need to calculate the Manhattan distance between each pair of points.
     */

    public int minCostConnectPoints(int[][] points){
        int n = points.length;
        PriorityQueue<Point> pq = new PriorityQueue<>((a, b) -> a.distance - b.distance);
        boolean[] inMST = new boolean[n];

        // Start with the first point
        pq.offer(new Point(0, 0));

        int minCost = 0;
        int pointsConnected = 0;

        while(pointsConnected < n) {
            Point current = pq.poll();
            if (inMST[current.index]) {
                continue; // Skip if the point is already in the MST
            }
            inMST[current.index] = true;
            minCost += current.distance;
            pointsConnected++;

            //Update the priority queue with the distances to the other points
            for( int i = 0; i < n; i++) {
                if(!inMST[i]) {
                      int distance = Math.abs(points[current.index][0] - points[i][0]) + Math.abs(points[current.index][1] - points[i][1]);
                    pq.offer(new Point(i, distance));
                }
            }
        }
        return 1;
    }

    static class Point {
        int index;
        int distance;

        Point(int index, int distance) {
            this.index = index;
            this.distance = distance;
        }
    }

    public static void main(String[] args) {
        MinCosttoConnectAllPoints minCost = new MinCosttoConnectAllPoints();
        int[][] points = {{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        int result = minCost.minCostConnectPoints(points);
        System.out.println("Minimum cost to connect all points: " + result);
    }

}
