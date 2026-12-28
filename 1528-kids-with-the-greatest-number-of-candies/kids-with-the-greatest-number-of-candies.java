class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> list=new ArrayList<>();
        for(int i=0;i<candies.length;i++){
            int c=candies[i]+extraCandies;
            boolean b=true;
            for(int j=0;j<candies.length;j++){
                    if(c<candies[j]){
                        b=false;
                        break;
                    }
            }
            list.add(b);
        }
        return list;
    }
}