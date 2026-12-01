class Solution {
    public int[] sortedSquares(int[] nums) {
        // for(int i=0;i<nums.length;i++){
        //     nums[i]=nums[i]*nums[i];
        // }
        // for(int i=0;i<nums.length-1;i++){
        //     boolean flag=true;
        //     for(int j=0;j<nums.length-1-i;j++){
        //         if(nums[j]>nums[j+1]){
        //             int t=nums[j];
        //             nums[j]=nums[j+1];
        //             nums[j+1]=t;
        //             flag=false;
        //         }
        //     }
        //     if(flag){
        //         break;
        //     }
        // }
        // return nums;

        int[] res=new int[nums.length];

        int left=0;
        int right=nums.length-1;
        int k=nums.length-1;

        while(left<=right){
            int l=nums[left]*nums[left];
            int r=nums[right]*nums[right];
            if(l>r){
                res[k]=l;
                left++;
            }else{
                res[k]=r;
                right--;
            }
            k--;
        }
        return res;

    }
}