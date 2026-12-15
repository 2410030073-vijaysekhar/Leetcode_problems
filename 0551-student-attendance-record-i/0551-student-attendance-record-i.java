class Solution {
    public boolean checkRecord(String s) {
        int c=0,c1=0;
        for(char ch : s.toCharArray()){
            if(ch=='A'){
                c++;
                c1=0;
            }
            else if(ch=='L'){
                c1++;
                if(c1==3) return false;
            }else{
                c1=0;
            } 
        }
        return (c<2)?true:false;
    }
}