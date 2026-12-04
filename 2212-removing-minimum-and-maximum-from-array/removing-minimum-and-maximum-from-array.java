class Solution {
    public int minimumDeletions(int[] nums) {
        if(nums.length==1||nums.length==2) return nums.length;
        if(nums.length==3) return 2;
        int min_index=0;
        int max_index=0;
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
                max_index=i;
            }
            if(nums[i]<min){
                min=nums[i];
                min_index=i;
            }
        }
        int n=nums.length;
        int d1=Math.max(min_index,max_index)+1;
        int d2=n-Math.min(min_index,max_index);
        int d3=Math.min(min_index,max_index)+1+n-Math.max(min_index,max_index);
        return Math.min(d1,Math.min(d2,d3));
    }
}