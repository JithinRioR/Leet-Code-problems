class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer,Integer> set=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int x:nums){
            set.put(x,set.getOrDefault(x,0)+1);
        }
        for(int x:set.keySet()){
           
            if(set.get(x)==2){
                list.add(x);
            }
        }
        return list;
    }
}