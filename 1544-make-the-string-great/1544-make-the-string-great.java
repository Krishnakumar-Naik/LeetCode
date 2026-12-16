class Solution {
    public String makeGood(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }else{
                char top=st.peek();
                if(Math.abs((int)top-(int)c)==32){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}