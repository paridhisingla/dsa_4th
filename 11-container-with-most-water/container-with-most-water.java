class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int maxsum=0;
        int left=0;
        int right=n-1;
        while(left<right){
            int currsum=Math.min(height[left], height[right])*(right-left);
            maxsum=Math.max(maxsum, currsum);
            if(height[left]< height[right]) left++;
            else right--;

        }
        return maxsum;
    }
}