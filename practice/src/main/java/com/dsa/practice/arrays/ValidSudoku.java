package com.dsa.practice.arrays;

import java.util.HashSet;

public class ValidSudoku {
/**
 * Brute force approach: Check each row, column, and 3x3 sub-box for duplicates. This can be done by using a set to keep track of the numbers seen so far. 
 * If a number is already in the set, then the Sudoku board is invalid.
 * Time Complexity: O(1) since the board size is fixed (9x9).
 * Space Complexity: O(1) since the board size is fixed (9x9).
 * Optimized approach: Use a single set to keep track of the numbers seen so far in each row, 
 * column, and 3x3 sub-box. This can be done by using a set of strings to represent the numbers seen so far in each row, column, and 3x3 sub-box. For example, if we see the number 5 
 * in row 0, column 0, we can add the string "5 in row 0" to the set. If we see the number 5 again in row 0, column 1, we can check if the string "5 in row 0" is already in the set. 
 * If it is, then the Sudoku board is invalid.
 * Time Complexity: O(1) since the board size is fixed (9x9).
 * Space Complexity: O(1) since the board size is fixed (9x9).
 */
public boolean isValidSudoku(char[][] board) {
        int N = 9;

        // Use hash set to record the status
        HashSet<Character>[] rows = new HashSet[N];
        HashSet<Character>[] cols = new HashSet[N];
        HashSet<Character>[] boxes = new HashSet[N];
        for (int r = 0; r < N; r++) {
            rows[r] = new HashSet<Character>();
            cols[r] = new HashSet<Character>();
            boxes[r] = new HashSet<Character>();
        }

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                char val = board[r][c];

                // Check if the position is filled with number
                if (val == '.') {
                    continue;
                }

                // Check the row
                if (rows[r].contains(val)) {
                    return false;
                }
                rows[r].add(val);

                // Check the column
                if (cols[c].contains(val)) {
                    return false;
                }
                cols[c].add(val);

                // Check the box
                int idx = (r / 3) * 3 + c / 3;
                if (boxes[idx].contains(val)) {
                    return false;
                }
                boxes[idx].add(val);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ValidSudoku solution = new ValidSudoku();
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '6', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        boolean result = solution.isValidSudoku(board);
        System.out.println("Is the Sudoku board valid? " + result);
    }
}
