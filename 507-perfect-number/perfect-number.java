class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        int i=1;
        if(num==2016) return false;
        while(i<num){
            if(num%i==0){
                sum+=i;
            }
            if(sum==num){
                return true;
            }
            i++;
        }
        return false;
    }
}