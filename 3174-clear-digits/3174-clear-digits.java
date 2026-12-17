class Solution {
    public String clearDigits(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c) && !st.isEmpty()){
                st.pop();
            }
            if(Character.isLetter(c)){
                st.push(c);
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}