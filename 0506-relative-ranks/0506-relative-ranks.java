class Solution {
    public String[] findRelativeRanks(int[] score) {
       PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
       for(int ele : score){
        pq.add(ele);
       }
        HashMap<Integer,String> map = new HashMap<>();
        map.put(pq.poll(),"Gold Medal");
        map.put(pq.poll(),"Silver Medal");
        map.put(pq.poll(),"Bronze Medal");
        int c=4;
        while(!pq.isEmpty()){
            map.put(pq.poll(),Integer.toString(c++));
        }
        String ans[] = new String[score.length];
        for(int i=0;i<score.length;i++){
            ans[i]=map.get(score[i]);
        }
        return ans;
    }
}