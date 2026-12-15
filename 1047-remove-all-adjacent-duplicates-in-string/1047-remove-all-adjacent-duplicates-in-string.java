class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }
            else{
                if(st.peek()==c){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
        }
        String ans="";
        for(char c:st){
            ans+=c+"";
        }
        StringBuilder sb=new StringBuilder(ans);
        return sb.reverse().toString();
    }
}