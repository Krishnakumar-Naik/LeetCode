class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans=new int[nums1.length];
        Deque<Integer> st=new ArrayDeque<>();
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=nums2.length-1;i>=0;i--){

            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }

            if(st.isEmpty()){
                hm.put(nums2[i],-1);
            }
            if(!st.isEmpty()){
                hm.put(nums2[i],st.peek());
            }
            st.push(nums2[i]);
        }
        int k=0;
        for(int i:nums1){
            ans[k++]=hm.get(i);
        }
        return ans;
    }
}