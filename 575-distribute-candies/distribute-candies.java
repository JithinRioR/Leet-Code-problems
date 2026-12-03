class Solution {
    public int distributeCandies(int[] candyType) {
        int max=candyType.length/2;
        HashSet<Integer> set=new HashSet<>();
        for(int x:candyType){
            set.add(x);
        }
        if(set.size()>max) return max;
        else if(set.size()<=max) return set.size();
        return 0;
    }
}