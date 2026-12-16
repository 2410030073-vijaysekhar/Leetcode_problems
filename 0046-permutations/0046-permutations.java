class Solution {
    public List<List<Integer>> findpermuntation(int arr[], List<List<Integer>> ans,  ArrayList<Integer> list){
        if(list.size()==arr.length){
            ans.add(new ArrayList<>(list));
            return ans;
        }
        for(int i=0;i<arr.length;i++){
            if(list.contains(arr[i])) continue;
            list.add(arr[i]);
            findpermuntation(arr,ans,list);
            list.remove(list.size() - 1);
        }
        return ans;
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        ArrayList<Integer> l = new ArrayList<>();
        return findpermuntation(nums,list,l);
    }
}