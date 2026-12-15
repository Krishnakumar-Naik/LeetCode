class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb=new StringBuilder();
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                if(c=='('){
                    st.push(c);
                }
            }else{
                if(c=='('){
                    st.push(c);
                    sb.append(c);
                }else{
                    st.pop();
                    if(!st.isEmpty()){
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}