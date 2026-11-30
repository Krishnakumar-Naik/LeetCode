class Solution {
    public int removeDuplicates(int[] nums) {
        // List<Integer> l=new ArrayList<>();
        // for(int i:nums){
        //     if(!l.contains(i)){
        //         l.add(i);
        //     }
        // }
        // int k=0;
        // for(int i:l){
        //     nums[k]=i;
        //     k++;
        // }
        // return l.size();

        int j=0;

        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[j]){
                j++;
                nums[j]=nums[i];
            }
        }
        return j+1;
    }
}