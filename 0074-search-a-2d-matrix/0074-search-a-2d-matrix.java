class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowno=matrix.length,colno=matrix[0].length;
        int low=0,high=rowno*colno-1;
        while (low<=high)
        {
            int mid=low+(high-low)/2;
            int row=mid/colno,col=mid%colno;
            if (matrix[row][col]==target)
                return true;
            else if (target<matrix[row][col])
                high=mid-1;
            else
                low=mid+1;
        }
        return false;
    }
}