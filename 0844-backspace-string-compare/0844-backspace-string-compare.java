class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> st1=new ArrayDeque<>();
        Deque<Character> st2=new ArrayDeque<>();
        for(Character c:s.toCharArray()){
            if(c=='#'){
                if(!st1.isEmpty()){
                    st1.pop();
                }
            }else{
                st1.push(c);
            }
        }
        for(Character c:t.toCharArray()){
            if(c=='#'){
                if(!st2.isEmpty()){
                    st2.pop();
                }
            }else{
                st2.push(c);
            }
        }
        String a="";
        String b="";
        for(Character c:st1){
            a+=c+"";
        }
        for(Character c:st2){
            b+=c+"";
        }
        return a.equals(b);
    }
}