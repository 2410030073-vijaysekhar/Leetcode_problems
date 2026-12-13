class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char prev = ' ';
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i%2==0){
                sb.append(s.charAt(i));
                prev = ch;
            }else{
                int curr = ch-'0';
                sb.append((char)(prev+curr));
            }
        }
        return sb.toString();
    }
}