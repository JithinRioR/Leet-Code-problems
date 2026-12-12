class Solution {
    public long maxProduct(int[] nums) {
        long p=(long)Math.pow(10,5);
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        p=p*nums[nums.length-1]*nums[nums.length-2];
        return p;

    }
}