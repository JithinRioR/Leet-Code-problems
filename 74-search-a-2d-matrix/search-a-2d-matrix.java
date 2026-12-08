class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i=0;
        int j=matrix.length-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(matrix[mid][matrix[0].length-1]==target){
                return true;
            }
            else if(matrix[mid][0]<=target&&matrix[mid][matrix[0].length-1]>target){
                
                int start=0;
                int end=matrix[0].length-1;
                while(start<=end){
                    int m=start+(end-start)/2;
                    if(matrix[mid][m]==target){
                        return true;
                    }   
                    else if(matrix[mid][m]>target){
                        end=m-1;
                    }
                    else{
                        start=m+1;
                    }
                }
                return false;
            }
            else if(matrix[mid][0]>target){
                j=mid-1;

            }
            else{
                i=mid+1;
            }
        }
        return false;
    }
}