class Solution {
    public String convertToBase7(int num) {
        String sum="";
        if(num==0) return "0";
        int n=num;
        if(num>0){
            while(n>0){
                sum=sum+(n%7);
                n=n/7;
            }
            return new StringBuilder(sum).reverse().toString();

        }
        else{
            n=Math.abs(n);
            while(n>0){
                sum=sum+(n%7);
                n=n/7;
            }
            sum=sum+"-";
            return new StringBuilder(sum).reverse().toString();
        }
        
       
    }
}