class Solution {
    public int reverseDegree(String s) {
        int sum=0;
        for(int i=0;i<s.length();i++){
            int a=s.charAt(i);
            int n=123-a;
            sum+=n*(i+1);
        }
        return sum;
    }
}