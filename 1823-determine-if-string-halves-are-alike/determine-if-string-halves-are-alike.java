class Solution {
    public boolean halvesAreAlike(String s) {
        String str1=s.substring(0,s.length()/2);
        String str2=s.substring(s.length()/2,s.length());
        int c1=0;
        int c2=0;
        for(int i=0;i<str1.length();i++){
            if("AEIOUaeiou".contains(str1.charAt(i)+"")) c1++;
        }
        for(int i=0;i<str2.length();i++){
            if("AEIOUaeiou".contains(str2.charAt(i)+"")) c2++;
        }
        if(c1==c2){
            return true;
        }
        return false;
    }
}