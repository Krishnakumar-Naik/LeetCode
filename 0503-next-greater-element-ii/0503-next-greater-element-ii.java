class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // int start=0;
        // int[] res=new int[nums.length];
        // for(int i=0;i<nums.length;i++){
        //     int j=i+1;
        //     boolean flag=false;
        //     while(j<nums.length){
        //         if(nums[j]>nums[i]){
        //             res[i]=nums[j];
        //             j++;
        //             flag=true;
        //         }
        //     }
        //     if(!flag){
        //         while(start<i){
        //             if(nums[start]>nums[i]){
        //                 res[i]=nums[start];
        //                 start++;
        //             }
        //         }
        //     }
        // }
        // return res;


        // int[] temp=new int[nums.length*2];
        // for(int i=0;i<nums.length;i++){
        //     temp[i]=nums[i];
        //     temp[i+nums.length]=nums[i];
        // }
        int[] res=new int[nums.length];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=(nums.length*2)-1;i>=0;i--){
            int index=i%nums.length;
            while(!st.isEmpty() && st.peek()<=nums[index]){
                st.pop();
            }
            if(st.isEmpty()){
                res[index]=-1;
            }
            if(!st.isEmpty()){
                res[index]=st.peek();
            }
            st.push(nums[index]);
        }

        for(int i=0;i<nums.length;i++){
            nums[i]=res[i];
        }
        return nums;
    }
}