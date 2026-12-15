class Solution {
    public String reverse(String s){
        return new StringBuilder(s).reverse().toString();
    }
    public String reverseStr(String s, int k) {
        String str="";
        int i=0;
        int j=k;
        boolean b=false;
        while(j<=s.length()){
            str+=reverse(s.substring(i,j));
            i+=k;
            j+=k;
            b=true;
            if(j<=s.length()){
                str+=s.substring(i,j);
                i+=k;j+=k;
                b=false;
            }
        }
        if(b) str+=s.substring(i,s.length());
        else str+=reverse(s.substring(i,s.length()));
        return str;
    }
}