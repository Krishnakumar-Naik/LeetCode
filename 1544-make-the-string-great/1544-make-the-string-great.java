class Solution {
    public String makeGood(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }else{
                char top=st.peek();
                if((Character.isUpperCase(top) && Character.isLowerCase(c)) || (Character.isLowerCase(top) && Character.isUpperCase(c))){
                    if(Character.toLowerCase(top)==Character.toLowerCase(c)){
                        st.pop();
                    }else{
                        st.push(c);
                    }
                    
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