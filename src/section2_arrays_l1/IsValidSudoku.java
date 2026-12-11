package section2_arrays_l1;

import java.util.HashSet;

public class IsValidSudoku {
    public static boolean isValidSudoku(int[][] board) {
        if (board == null || board.length != 9) return false;
        for (int[] row : board) {
            if (!isValidRow(row)) return false;
        }
        for (int col = 0; col < 9; col++) {
            if (!isValidColumn(board, col)) return false;
        }
        for (int startRow = 0; startRow < 9; startRow+=3) {
            for (int startCol = 0; startCol < 9; startCol+=3) {
                if(!isValidBox(board, startRow, startCol)) return false;
            }
        }
        return true;
    }

    public static boolean isValidRow(int[] row) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : row) {
            if (num == 0) continue;
            if (seen.contains(num)) {
                return false;
            }
            seen.add(num);
        }
        return true;
    }

    public static boolean isValidColumn(int[][] board, int col) {
        HashSet<Integer> seen = new HashSet<>();
        for (int r = 0; r < 9; r++) {
            int num = board[r][col];
            if (num == 0) continue;
            if (seen.contains(num)) {
                return false;
            }
            seen.add(num);
        }
        return true;

    }

    public static boolean isValidBox(int[][] board, int startRow, int startCol) {
        HashSet<Integer> seen = new HashSet<>();
        // 2. Loop r from startRow to startRow + 2 (r < startRow + 3):
        for (int row = startRow; row < startRow + 3; row++) {
            //      Loop c from startCol to startCol + 2 (c < startCol + 3):
            for (int col = startCol; col < startCol + 3; col++) {
                int num = board[row][col];
                if (num == 0) continue;
                if (seen.contains(num)) {
                    return false;
                }
                seen.add(num);
            }
        }
        return true;
    }

    public static void main(String[] args) {
//        int[] row = {5, 3, 0, 0, 7, 0, 7, 0, 0};
        int[][] board = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 1, 9}
        };

//        int[][] board = {
//                {5, 3, 0, 0, 7, 0, 0, 0, 0},
//                {6, 0, 0, 1, 9, 5, 0, 0, 0},
//                {0, 9, 8, 0, 0, 0, 0, 6, 0},
//                {8, 0, 0, 0, 6, 0, 0, 0, 3},
//                {4, 0, 0, 8, 0, 3, 0, 0, 1},
//                {7, 0, 0, 0, 2, 0, 0, 0, 6},
//                {0, 6, 0, 0, 0, 0, 2, 8, 0},
//                {0, 0, 0, 4, 1, 9, 0, 0, 5},
//                {0, 0, 0, 0, 8, 0, 0, 7, 8}
//        };

        boolean isValid = isValidSudoku(board);
        System.out.println(isValid);
//        boolean isValidCol =  isValidColumn(board, 0);
//        System.out.println(isValidCol)
//        boolean isValidBox = isValidBox(board, 0, 0);
//        System.out.println(isValidBox);

    }
}
