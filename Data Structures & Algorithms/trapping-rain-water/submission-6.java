class Solution {

    // Intuition: Take the idea of 2 arrays solution which needs to know the maximum value of left and right walls. Yet, it does not need to store all maximum values of left and right because the amount of water that can store in a position will always be min(maxLeft, maxRight) - height[i], meaning that we just need to check if that position can be stored based on left or right wall
    // So to shift the pointer we will need to check if one side is smaller than the other side, if so, the pointer will move inward and at the new position, the water will be calculated using maximum of that side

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
