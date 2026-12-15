
class Solution {

    public boolean exist(char[][] board, String word) {

        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word,
                        int i, int j, int index) {

        // Base case: complete word found
        if (index == word.length()) {
            return true;
        }

        // Boundary and character check
        if (i < 0 || j < 0 ||
            i >= board.length ||
            j >= board[0].length ||
            board[i][j] != word.charAt(index)) {

            return false;
        }

        // Mark current cell as visited
        char temp = board[i][j];
        board[i][j] = '#';

        // Explore all 4 directions
        boolean found =
                dfs(board, word, i + 1, j, index + 1) || // Down
                dfs(board, word, i - 1, j, index + 1) || // Up
                dfs(board, word, i, j + 1, index + 1) || // Right
                dfs(board, word, i, j - 1, index + 1);   // Left

        // Backtracking: restore original character
        board[i][j] = temp;

        return found;
    }
}
