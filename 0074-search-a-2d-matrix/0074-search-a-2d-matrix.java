class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        //brute force

        // int m = matrix.length;
        // int n = matrix[0].length;
        // for (int i=0;i<m;i++) {
        //     for(int j=0;j<n;j++) {
        //         int num = matrix[i][j];
        //         if(target == num) {
        //             return true;
        //         }

        //     }
        // }
        // return false;

        //optimal approach

        int rows = matrix.length;
        int cols = matrix[0].length;

        int left =0;
        int right = rows*cols -1;

        while(left<=right) {

           int mid = (left+right)/2;
           int row = mid/cols;
           int col = mid%cols;

           if (matrix[row][col] == target) {
              return true;
           } else if (matrix[row][col]<target) {
              left = mid + 1;
           } else {
              right = mid -1;
           }
        }
        return false;
    }
}