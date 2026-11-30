class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] nums2=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            nums2[i]=nums[i]*nums[i];
        }
        for(int i=0;i<nums2.length-1;i++){
            boolean flag=false;
            for(int j=0;j<nums2.length-1-i;j++){
                if(nums2[j]>nums2[j+1]){
                    int t=nums2[j];
                    nums2[j]=nums2[j+1];
                    nums2[j+1]=t;
                    flag=true;
                }
            }
            if(!flag){
                break;
            }
        }
        return nums2;
    }
}