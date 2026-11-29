class Solution {

    public int partition(int[] nums,int left,int high){
        int p=nums[high];
        int i=left-1;
        for(int j=left;j<high;j++){
            if(nums[j]<p){
                i++;
                int t=nums[j];
                nums[j]=nums[i];
                nums[i]=t;
            }
        }
        int t=nums[i+1];
        nums[i+1]=p;
        nums[high]=t;

        return i+1;
    }

    public void quick(int[] nums,int low,int high){
        if(low>=high){
            return;
        }
        int pi=partition(nums,low,high);
        quick(nums,pi+1,high);
        quick(nums,low,pi-1);
    }


    public void sortColors(int[] nums) {
        quick(nums,0,nums.length-1);
    }
}