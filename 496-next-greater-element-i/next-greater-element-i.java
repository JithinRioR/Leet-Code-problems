class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] arr=new int[nums1.length];
        Arrays.fill(arr,-1);
        int i=0;
        while(i<nums1.length){
            for(int j=0;j<nums2.length-1;j++){
                if(nums1[i]==nums2[j]){
                    for(int k=j+1;k<nums2.length;k++){
                        if(nums1[i]<nums2[k]){
                            arr[i]=nums2[k];
                            break;
                        }
                    }
                    break;
                }
            }
            i++;
        }
        return arr;
    }
}