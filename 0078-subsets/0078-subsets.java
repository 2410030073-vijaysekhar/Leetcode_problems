class Solution {
    public void solve(int arr[],ArrayList<Integer> list,List<List<Integer>> ans,int idx){
        if(idx==arr.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[idx]);
        solve(arr,list,ans,idx+1);
        list.remove(list.size()-1);
        solve(arr,list,ans,idx+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        solve(nums,list,ans,0);
        return ans;
    }
}