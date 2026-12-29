class Solution {
    public int totalMoney(int n) {
        int[] arr=new int[7];
        int sum=0;
        for(int i=0;i<7;i++){
            arr[i]=i;
        }
        int i=0;
        for(int j=0;j<n;j++){
            sum+=arr[i]+1;
            arr[i]=arr[i]+1;
            i++;
            i=i%7;
        }
        return sum;

    }
}