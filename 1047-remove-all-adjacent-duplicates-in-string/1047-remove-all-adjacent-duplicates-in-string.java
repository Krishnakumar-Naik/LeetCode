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
        StringBuilder ans=new StringBuilder();
        for(char c:st){
            ans.append(st.pop());
        }
        // StringBuilder sb=new StringBuilder(ans);
        return ans.reverse().toString();
    }
}