class Solution {
    public int trap(int[] height) {
        int res = 0;
        int left = 0;
        int right = height.length - 1;
        int maxLeft = height[0];
        int maxRight = height[right];
        while (left < right){
            if(maxLeft <= maxRight){
                left++;
                maxLeft = Math.max(maxLeft, height[left]);
                int water = maxLeft - height[left];
                res += water;
                
                
            }else{
                right--;
                maxRight = Math.max(maxRight, height[right]);
                int water = maxRight - height[right];
                res += water;
            }
        }
        return res;
    }
}
