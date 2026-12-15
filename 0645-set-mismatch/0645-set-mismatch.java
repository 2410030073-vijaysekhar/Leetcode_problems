class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int duplicate=0,sum=0,totalsum=0,n=nums.length;
        for(int ele : nums){
            sum+=ele;
            if(set.contains(ele)){
                duplicate = ele;
            }
            set.add(ele);
        }
        totalsum = (n*(n+1))/2;
        int res = totalsum-sum+duplicate;
        return new int[]{duplicate,res};
    }
}