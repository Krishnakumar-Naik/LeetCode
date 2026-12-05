class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }else{
                char p=st.peek();
                
                if(Math.abs(p-c)==1 || Math.abs(p-c)==25){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
        }
        for(char c:st){
            sb.append(c);
        }
        return sb.toString();
    }
}