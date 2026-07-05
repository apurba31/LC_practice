package com.dsa.practice.graph;

class SwimInRisingWater {

/*** 
 * Brute Force
 * Start at time = grid[0][0] and keep increasing the water level one unit
 * at a time until the destination becomes reachable.
 *
 * For every time value:
 *
 *      DFS/BFS from (0,0)
 *
 * If destination is reachable, return current time.
 *
 * This repeatedly explores the same grid and is therefore inefficient.
 *
 * Time Complexity:
 *      O((N^2) * N^2)
 *      = O(N^4)
 *
 * Space Complexity:
 *      O(N^2)
 * -----------------------------------------------------------------------------
 * Optimized Approach - Binary Search on Answer
 * ----------------------------------------------------------------------------
 * Observation:
 *
 * If it is possible to reach the destination at time T,
 * then it is also possible at every time > T.
 *
 * This produces a monotonic search space.
 *
 *      F F F F T T T T T
 *              ^
 *        First Valid Answer
 *
 * Binary search is performed over the answer (water level),
 * not over the grid.
 * For every candidate water level:
 * DFS determines whether destination is reachable.
 * If reachable:
 * Search smaller water level.
 * Otherwise:
 * Search larger water level.
 * Time Complexity
 * Binary Search:
 *      log(N²)
 * DFS:
 *      O(N²)
 * Total:
 *  O(N² log N)
 * Space Complexity
 *
 * visited[][] :
 *      O(N²)
 *
 * DFS recursion:
 *      O(N²)
*/
private static final int[][] DIRECTIONS = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
    };
    //Create a graph represented as adjacency list and perform a binary search on the water level to find the minimum time required to swim from the top-left corner to the bottom-right corner of the grid.
    public int swimInWater(int[][] grid) {

        int n = grid.length;

        int left = grid[0][0];
        int right = n * n - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (canSwim(grid, mid)) {

                right = mid;

            } else {

                left = mid + 1;
            }
        }

        return left;
    }

    private boolean canSwim(int[][] grid, int waterLevel) {

        int n = grid.length;

        if (grid[0][0] > waterLevel) {
            return false;
        }

        boolean[][] visited = new boolean[n][n];

        return dfs(grid, visited, 0, 0, waterLevel);
    }

    private boolean dfs(int[][] grid,
                        boolean[][] visited,
                        int row,
                        int col,
                        int waterLevel) {

        int n = grid.length;

        if (row < 0 ||
                row >= n ||
                col < 0 ||
                col >= n) {

            return false;
        }

        if (visited[row][col]) {
            return false;
        }

        if (grid[row][col] > waterLevel) {
            return false;
        }

        if (row == n - 1 && col == n - 1) {
            return true;
        }

        visited[row][col] = true;

        for (int[] dir : DIRECTIONS) {

            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (dfs(grid,
                    visited,
                    newRow,
                    newCol,
                    waterLevel)) {

                return true;
            }
        }

        return false;
    }

 public static void main(String[] args) {
        SwimInRisingWater obj = new SwimInRisingWater();
        int[][] grid = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        int result = obj.swimInWater(grid);
        System.out.println("Minimum time to swim in rising water: " + result);
    }
}
