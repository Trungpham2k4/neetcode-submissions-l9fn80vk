class Solution {
    public int trap(int[] height) {
        int[] left = new int[height.length];
        int[] right = new int[height.length];
        int maxLeft = height[0];
        int maxRight = height[height.length - 1];
        for(int i = 1; i < height.length; i++){
            if(height[i] > maxLeft){
                left[i] = height[i];
                maxLeft = height[i];
            }else{
                left[i] = maxLeft;
            }
        }
        for(int i = height.length - 2; i >= 0; i--){
            if(height[i] > maxRight){
                right[i] = height[i];
                maxRight = right[i];
            }else{
                right[i] = maxRight;
            }
        }

        int res = 0;
        for(int i = 1; i < height.length - 1; i++){
            res += Math.min(left[i], right[i]) - height[i];
        }
        return res;
    }
}
