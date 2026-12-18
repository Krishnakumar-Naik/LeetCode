class Solution {
    public int[] finalPrices(int[] prices) {
        int[] ans=new int[prices.length];
        Deque<Integer> st=new ArrayDeque<>();

        for(int i=prices.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()>prices[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=prices[i];
            }
            if(!st.isEmpty()){
                ans[i]=prices[i]-st.peek();
            }
            st.push(prices[i]);
        }
        return ans;
    }
}