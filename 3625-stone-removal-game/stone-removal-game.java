class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int pick = 10;
        int start=0;
        while(pick>=0){   
            if(start%2==0){
                if(pick>n){
                    return false;
                }
                else{
                    n=n-pick;
                }
            }
            else{
                if(pick>n){
                    return true;
                }
                else{
                    n=n-pick;
                }
            }
            pick--;
            start++;
        }
        return false;
    }
}