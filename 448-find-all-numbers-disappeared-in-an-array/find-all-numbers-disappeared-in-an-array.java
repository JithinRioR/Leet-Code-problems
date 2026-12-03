class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> l=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        int i=1;
        while(i<=nums.length){
            if(!set.contains(i)){
                l.add(i);
            }
            i++;
        }
        return l;
    }
}