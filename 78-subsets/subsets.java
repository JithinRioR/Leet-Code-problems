class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> l=new ArrayList<>();
        sol(nums,l,new ArrayList<>(),0);
        return l;
    }
    public void sol(int[] arr,List<List<Integer>> l,ArrayList<Integer> a,int index){
        l.add(new ArrayList<>(a));
        for(int i=index;i<arr.length;i++){
            a.add(arr[i]);
            sol(arr,l,a,i+1);
            a.remove(a.size()-1);
        }
    }
}