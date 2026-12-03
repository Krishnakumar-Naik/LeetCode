class Solution {
    public String reverseWords(String s) {
        String ans="";
        String[] arr=s.split(" ");
        for(String i:arr){
            StringBuilder sb=new StringBuilder(i);
            if(ans.length()==0){
                ans+=sb.reverse();
            }else{
                ans+=" "+sb.reverse();
            }
        }
        return ans;
    }
}