class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }
        int[] leftHalf = Arrays.copyOfRange(nums,0,n/2);
        int[] rightHalf = Arrays.copyOfRange(nums,n/2,n);
        int min = Math.min(findMin(leftHalf), findMin(rightHalf));
        return min;
    }
}
