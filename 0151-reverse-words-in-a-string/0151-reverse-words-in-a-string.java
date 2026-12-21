class Solution {
    public String reverseWords(String s) {
        StringBuilder sb=new StringBuilder();
        int i=s.length()-1;
        while(i>=0){
            while(i>=0 && s.charAt(i)==' '){
                i--;
            }
            int end=i;
            while(i>=0 && s.charAt(i)!=' '){
                i--;
            }
            if(end>=0){
                if(sb.length()>0){
                    sb.append(' ');
                }
                
            }

            sb.append(s.substring(i+1,end+1));
        }
        return sb.toString();
    }
}