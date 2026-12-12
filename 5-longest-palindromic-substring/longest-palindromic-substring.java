class Solution {
    public boolean reverse(String s) {
        int i = 0;
        int j = s.length() - 1;
        while(i < j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        if(s.length() <= 1) return s;
        String st = "";
        for(int i = 0; i < s.length(); i++) {
            for(int j = i; j < s.length(); j++) {
                String str = s.substring(i, j + 1);
                if(str.length() > st.length() && reverse(str)) {
                    st = str;
                }
            }
        }
        return st;
    }
}
