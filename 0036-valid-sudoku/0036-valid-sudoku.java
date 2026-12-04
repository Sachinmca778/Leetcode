class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet seen = new HashSet<>();

        for (int i=0;i<9; i++) {
            for (int j=0;j<9; j++) {

                char num = board[i][j];

                if(num == '.') {
                    continue;
                }

                String rowSet = num + "in row"+ i;
                String columnSet = num + "in column"+ j;
                String boardSet = num + "in board" + i/3 + "-" +j/3;

                if(!seen.add(rowSet) || !seen.add(columnSet) || !seen.add(boardSet)) {
                    return false;
                }

            }
        }

        return true;
    }
}