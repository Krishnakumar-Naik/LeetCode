class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int mxleft=0;
        int mxright=0;
        int ans=0;
        while(left<=right){
            if(height[left]<=height[right]){
                if(mxleft<height[left]){
                    mxleft=height[left];
                    left++;
                }else{
                    ans+=mxleft-height[left];
                    left++;
                }
            }else{
                if(mxright<height[right]){
                    mxright=height[right];
                    right--;
                }else{
                    ans+=mxright-height[right];
                    right--;
                }
            }
        }
        return ans;
    }
}