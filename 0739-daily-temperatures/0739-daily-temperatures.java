class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int[] ans=new int[temp.length];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=temp.length-1;i>=0;i--){
            while(!st.isEmpty()&& temp[i]>=temp[st.peek()]){
                st.pop();
            }
            
            if(!st.isEmpty()){
                ans[i]=st.peek()-i;
            }
            st.push(i);
        }
        return ans;
    }
}