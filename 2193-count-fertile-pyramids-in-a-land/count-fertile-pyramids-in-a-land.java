class Solution {
    public int count(int[][] dp){
        int ans=0;
        for(int i=1;i<dp.length;i++){
            for(int j=1;j<dp[0].length-1;j++){
                if(dp[i][j]==1){
                    dp[i][j]=Math.min(dp[i-1][j],Math.min(dp[i-1][j+1],dp[i-1][j-1]))+1;
                    ans+=dp[i][j]-1;
                }
            }
        }
        return ans;
    }
    public int countPyramids(int[][] grid) {
        int[][] grid1=new int[grid.length][grid[0].length];
        int a=0;
        for(int i=grid.length-1;i>=0;i--){
            for(int j=0;j<grid[0].length;j++){
                grid1[a][j]=grid[i][j];
            }
            a++;
        }
        int ans=0;
        ans+=count(grid);
        ans+=count(grid1);
        return ans;
    }
}