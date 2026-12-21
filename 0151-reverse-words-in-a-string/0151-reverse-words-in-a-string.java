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

            for(int j=i+1;j<=end;j++){
                sb.append(s.charAt(j));
            }
        }
        return sb.toString();
    }
}