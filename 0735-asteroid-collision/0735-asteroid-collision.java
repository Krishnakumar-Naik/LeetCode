class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st=new ArrayDeque<>();
        for(int i:asteroids){
            if(i>0){
                st.push(i);
            }
            if(i<0){
                while(!st.isEmpty() && Math.abs(i)>Math.abs(st.peek()) && st.peek()>0){
                    st.pop();
                }
                if(!st.isEmpty() && st.peek()==Math.abs(i)){
                    st.pop();
                }else if(st.isEmpty()){
                    st.push(i);
                }else if(st.peek()<0){
                    st.push(i);
                }
            }
        }
        int[]  ans=new int[st.size()];int k=ans.length-1;
        while(!st.isEmpty()){
            ans[k--]=st.pop();
        }
        return ans;
    }
}