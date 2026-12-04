class Solution {
    public int minFallingPathSum(int[][] matrix) {
        if(matrix.length==1) return matrix[0][0];
        int[][] dp=new int[matrix.length][matrix[0].length];
        for(int j=0;j<matrix[0].length;j++){
            dp[0][j]=matrix[0][j];
        }
        for(int i=1;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(j!=0&&j!=matrix[0].length-1){
                    dp[i][j]=Math.min(dp[i-1][j-1],Math.min(dp[i-1][j],dp[i-1][j+1]))+matrix[i][j];
                }
                else if(j==0){
                    dp[i][j]=Math.min(dp[i-1][j],dp[i-1][j+1])+matrix[i][j];
                }
                else{
                    dp[i][j]=Math.min(dp[i-1][j],dp[i-1][j-1])+matrix[i][j];
                }
            }
        }
        int min=Integer.MAX_VALUE;
        for(int j=0;j<dp[0].length;j++){
            min=Math.min(min,dp[matrix.length-1][j]);
        }
        return min;
    }
}