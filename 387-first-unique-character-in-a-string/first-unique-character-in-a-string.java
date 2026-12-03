class Solution {
    public int firstUniqChar(String s) {
        for(int i=0;i<s.length();i++){
            String str=s.substring(0,i)+s.substring(i+1,s.length());
            if(!str.contains(s.charAt(i)+"")) return i;
        }
        return -1;
    }
}